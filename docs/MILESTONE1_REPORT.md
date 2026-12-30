
# Software Testing Semester Project Report

## Cover Information

- Course: Software Testing (2010031410)
- Milestones: 1 and 2
- Group number: [Enter group number]
- Student names and IDs:
  - Raghad Hussien Dakhlalala Alsbehat – 2338089
  - Yassmeen Hussein Alhamaeidi – 2241551
  - Nawal Hamza Thamer Alzagareet – 2144005

- Repository URL: https://github.com/Yassmeen-Alhamedi/ticket-booking-testing.git
- Final commit hash: [Update after final documentation commit]

## 1. System and Test Scope

Milestone 1 implements the core ticket-booking workflow. The initial BookingRequest contains a customer ID, an event ID, a ticket quantity, and a price per ticket in cents. Milestone 2 extends the request with customer information used to calculate discounts: customer type, number of orders in the last year, and newsletter subscription status.

The booking workflow validates the basic request, calculates the subtotal, obtains the customer discount, calculates the final amount, checks event availability, requests payment, saves a successful booking, sends a confirmation, and returns the transaction ID.

The payment gateway (IPaymentGateway), notification service (INotificationService), and event repository (IEventRepository) are interfaces. DiscountCalculator is injected into BookingManager as a fourth dependency. Unit tests use Mockito test doubles for the external payment, notification, and repository services. The discount integration test uses the real DiscountCalculator to verify the interaction between discount calculation and booking payment.

Intentionally excluded: a GUI, a database implementation, a REST API, authentication, deployment, and real external payment or messaging integrations.

## 2. Milestone 1: Design and Testability

BookingManager initially received three dependencies through its constructor as interfaces and stored them in final fields. It did not create a gateway, notification service, or repository itself.

This supports testing in two ways. First, the behavior of each dependency can be controlled in tests. For example, isSoldOut can return true, or the payment gateway can return a failed-payment result, without requiring real external systems.

Second, the interactions with dependencies can be verified. For example, processPayment, saveBooking, and sendConfirmation must not be called when an event is sold out.

Failures are reported with exceptions:

- IllegalArgumentException for a null or invalid booking request.
- EventSoldOutException when the event is sold out.
- IllegalStateException when payment fails, represented by a null or blank transaction ID.

Request validation is kept in BookingManager.validateRequest, while BookingRequest acts as a data holder. This allows BookingManager to reject invalid requests before using any external dependency.

### 2.2 Milestone 2: Discount Integration in BookingManager

In Milestone 2, BookingManager was extended to apply customer-based discounts before processing payment.

Its constructor now receives four dependencies through constructor dependency injection:

- IEventRepository
- IPaymentGateway
- INotificationService
- DiscountCalculator

The booking workflow follows these steps:

1. Validate the basic booking information: customer ID, event ID, ticket quantity, and ticket price.
2. Calculate the subtotal using Math.multiplyExact(ticketQuantity, pricePerTicketInCents).
3. Call DiscountCalculator.calculateDiscount() using the customer's type, order history, and newsletter subscription status.
4. Calculate the discount amount using integer division:

   discountInCents = (subtotalInCents * discountPercentage) / 100

5. Calculate the final payment amount:

   finalAmountInCents = subtotalInCents - discountInCents

6. Check whether the event is sold out.
7. If the event is available, pass the final discounted amount to IPaymentGateway.
8. If payment succeeds, save the Booking with the final amount, send a confirmation, and return the transaction ID.

DiscountCalculator validates discount-specific inputs, including a null customer type, a negative order count, and the infeasible combination of a NEW customer with 10 or more orders. These checks are separate from the basic booking-request validation in BookingManager.

For example, a NEW customer with zero previous orders and no newsletter subscription receives a 5% discount. For two tickets costing 1,500 cents each, the subtotal is 3,000 cents. The discount is 150 cents, so the final payment amount is 2,850 cents.

The Milestone 1 booking tests were updated because BookingRequest gained three constructor parameters:

- customerType
- totalOrdersInLastYear
- subscribedToNewsletter

The successful-booking and failed-payment tests were also updated to expect the discounted payment amount rather than the original subtotal. The original test scenarios and expected booking behavior were preserved.

The dedicated BookingManagerDiscountIntegrationTest uses the real DiscountCalculator and Mockito test doubles for the external services. It verifies that the final discounted amount is passed to the payment gateway and stored in the Booking.

## 3. Milestone 1: TDD Evidence

### Behavior 1: Invalid Request (M1-US2)

- Red commit: e0c61f0
- Green commit: 119c0ee
- Refactor commit: combined with the Green commit.

Explanation:

The Red commit adds a parameterized test for invalid requests. It failed because the BookingRequest constructor threw an exception before BookingManager was reached.

The Green commit removed validation from the BookingRequest constructor so that BookingManager could reject invalid requests before using any dependency.

### Behavior 2: Sold-Out Event (M1-US3)

- Red commit: 6c45a76
- Green commit: 8757179
- Refactor commit: fd485a0

Explanation:

The Red commit expected a dedicated EventSoldOutException but failed because the implementation threw IllegalStateException.

The Green commit changed the exception to EventSoldOutException. The Refactor commit extracted the total amount calculation into a separate method and documented the exceptions.

## 4. Limitation of Mocking

A mock only returns what the test tells it to return, so it can hide a mismatch with a real dependency.

In the failed-payment test, processPayment is stubbed to return an empty string to represent a failure. A real payment gateway might instead throw an exception or return a different failure value.

The test could pass while the system behaves differently with the real dependency. Mock-based unit tests should therefore be complemented by contract or integration tests against real dependencies. Such external integrations are outside the scope of this project.

## 5. Milestone 2: Input Space Model

The DiscountCalculator input space contains three characteristics:

| Characteristic | Blocks | Validity |
|---|---|---|
| customerType | NEW, REGULAR, PREMIUM | Valid |
| customerType | null | Invalid |
| totalOrdersInLastYear | Less than 0 | Invalid |
| totalOrdersInLastYear | 0–9 | Valid |
| totalOrdersInLastYear | 10 or more | Valid, subject to constraints |
| subscribedToNewsletter | true, false | Valid |

### Disjointness

The blocks are disjoint because each input value belongs to exactly one block.

For example, an order count of 9 belongs only to the 0–9 block, while an order count of 10 belongs only to the 10-or-more block.

### Completeness

The blocks are complete because every possible order count is either negative, between 0 and 9, or at least 10.

Customer type is either one of the three defined values or null. Newsletter subscription is either true or false.

### Boundary Selection

The boundary at 10 orders is important because the 5% loyalty bonus starts at 10 orders.

The representative values 0, 9, and 10 help verify behavior around this boundary.

## 6. Constraints and Infeasible Combinations

The following combination is infeasible:

customerType = NEW and totalOrdersInLastYear >= 10.

A NEW customer cannot logically have 10 or more orders in the last year. The specification requires DiscountCalculator to reject this combination by throwing IllegalArgumentException.

The pair (NEW, 10 or more orders) is therefore excluded from the pair-wise table and tested separately.

Invalid inputs are also tested separately:

- customerType = null
- totalOrdersInLastYear < 0

These invalid blocks are not included in the valid pair-wise test set.

## 7. Pair-Wise Test Set

The following table contains six valid test rows for the three input characteristics.

| Row | Customer Type | Orders | Newsletter | Expected Discount |
|---|---|---|---|---|
| 1 | NEW | 0 | true | 7% |
| 2 | NEW | 9 | false | 5% |
| 3 | REGULAR | 5 | true | 10% |
| 4 | REGULAR | 10 | false | 13% |
| 5 | PREMIUM | 10 | true | 15% |
| 6 | PREMIUM | 3 | false | 10% |

### Discount Calculation Rules

- Base discount: 5%.
- Newsletter subscription bonus: 2%.
- REGULAR customer bonus: 3%.
- PREMIUM customer bonus: 5%.
- Loyalty bonus for 10 or more orders: 5%.
- Maximum discount: 15%.

### Coverage Justification

The three characteristics are:

- Customer type: 3 valid blocks.
- Order count: 2 valid blocks.
- Newsletter subscription: 2 valid blocks.

The feasible pairs are:

**Customer type × Order count**

- (NEW, 0–9): rows 1 and 2.
- (REGULAR, 0–9): row 3.
- (REGULAR, 10 or more): row 4.
- (PREMIUM, 0–9): row 6.
- (PREMIUM, 10 or more): row 5.

The infeasible pair (NEW, 10 or more) is excluded.

**Customer type × Newsletter**

- (NEW, true): row 1.
- (NEW, false): row 2.
- (REGULAR, true): row 3.
- (REGULAR, false): row 4.
- (PREMIUM, true): row 5.
- (PREMIUM, false): row 6.

**Order count × Newsletter**

- (0–9, true): rows 1 and 3.
- (0–9, false): rows 2 and 6.
- (10 or more, true): row 5.
- (10 or more, false): row 4.

There are 15 feasible pairs in total:

- 5 customer-type/order-count pairs.
- 6 customer-type/newsletter pairs.
- 4 order-count/newsletter pairs.

All 15 feasible pairs are covered by the six selected rows.

Six rows are also the minimum for this model because the customer-type × newsletter combination alone requires 3 × 2 = 6 rows.

For comparison, exhaustive testing of all valid combinations would require 10 rows. The six-row pair-wise set reduces the number of test cases while maintaining coverage of every feasible pair.

## 8. Limitation of Pair-Wise Testing

Pair-wise testing guarantees coverage of every pair of input blocks, but it does not guarantee coverage of every three-way combination.

A fault that occurs only when three particular values appear together may therefore be missed.

For example, the 15% discount cap is reached with PREMIUM, 10 or more orders, and newsletter subscription enabled:

5% + 5% + 5% + 2% = 17%, capped at 15%.

The selected table includes this combination in row 5. However, another valid pair-wise test set might not include it, so the maximum discount should also be checked with a focused test.

Pair-wise testing also uses representative values for each block. A fault at another value within the same block may be missed. Boundary values such as 0, 9, and 10 help reduce this risk.

Finally, pair-wise testing depends on the correctness of the input model. Missing characteristics or incorrect constraints can lead to incomplete testing.

Invalid inputs and infeasible combinations must be tested separately because they are not included in the valid pair-wise table.

## 9. Team Contribution Matrix

| Student Name and ID | Main Responsibilities | Key Files or Report Sections | Representative Commit Hashes | Contribution Confirmation |
|---|---|---|---|---|
| Yassmeen Hussein Alhamaeidi – 2241551 | Designed and implemented the initial BookingRequest class and tests. Developed the Milestone 2 ISP model, pair-wise test set, coverage justification, and limitation analysis. | BookingRequest.java, BookingRequestTest.java, docs/isp-model.md, report Sections 5–8 | b96e71a, 8e2bd72, d46d73c, 3a864c0, d085c0d, e3c6f58 | Pending team confirmation |
| Raghad Hussien Alsbehat – 2338089 | Contributed to Milestone 1 booking behavior and tests. Implemented the Milestone 2 DiscountCalculator rules, customer type enum, and discount tests. | BookingManagerSoldOutTest.java, BookingManagerFailedPaymentTest.java, booking interfaces, Event.java, CustomerType.java, DiscountCalculator.java, DiscountCalculatorTest.java | 57dc1bb, 93b1f31, 7bb5735, 119c0ee, 6c45a76, 8757179, fd485a0, 93a001e, 63a12bd, 30eac27 | Pending team confirmation |
| Nawal Hamza Thamer Alzagareet – 2144005 | Implemented the Milestone 1 BookingManager workflow; extended BookingRequest for Milestone 2; integrated DiscountCalculator into BookingManager; updated booking and request tests; added a discount integration test; and updated README. | BookingManager.java, BookingRequest.java, BookingRequestTest.java, BookingManagerSuccessfulBookingTest.java, BookingManagerFailedPaymentTest.java, BookingManagerSoldOutTest.java, BookingManagerInvalidRequestTest.java, BookingManagerDiscountIntegrationTest.java, README.md | 578d63d, b66ea35, b010447, 111851c | Pending team confirmation |

## Appendix A: AI Use Log

| Date | Tool | Purpose and Prompt Summary | Files or Sections Affected | How the Output Was Checked | Decision |
|---|---|---|---|---|---|
| 2026-11-27 | ChatGPT | Assistance with understanding Milestone 1 requirements, discussing BookingManager implementation, constructor dependency injection, request validation, total amount calculation, and drafting a successful booking test using JUnit 5 and Mockito. | BookingManager.java, BookingManagerSuccessfulBookingTest.java | Suggestions were compared with the official project requirements and the team's interface design. The affected tests were subsequently executed and reviewed. | Modified |
| Date to confirm with Yassmeen | Claude | Suggested ISP characteristics and blocks, the pair-wise table, coverage justification, and limitation wording for the DiscountCalculator model. A teammate review identified an error in the discount-cap explanation, which was corrected. | docs/isp-model.md, report Sections 5–8 | Yassmeen reviewed the sections, recalculated expected discounts manually, checked all 15 feasible pairs, and confirmed that the infeasible (NEW, >= 10) combination was excluded. | Modified |
| December 2026 – exact dates to confirm | ChatGPT | Assistance with extending BookingRequest, integrating DiscountCalculator into BookingManager through constructor dependency injection, updating Milestone 1 booking tests, and adding a discount integration test. | BookingRequest.java, BookingManager.java, BookingRequestTest.java, BookingManager tests, BookingManagerDiscountIntegrationTest.java | The example calculation was checked: 3,000 cents subtotal minus 150 cents discount equals 2,850 cents. The user ran mvn test and recorded 28 tests with zero failures and zero errors. | Modified |
| 2026-12-30 | ChatGPT | Assistance with reviewing and drafting the Milestone 2 report explanation, contribution matrix, README test-result note, and AI Use Log updates. | docs/MILESTONE1_REPORT.md, docs/templates/TEAM_CONTRIBUTION_MATRIX.md, README.md, AI_USE_LOG.md | Drafts were compared with the current source files, Git commit history, ISP model, and recorded Maven test output. | Modified |

## Student Responsibility

For every retained AI-assisted output, the team confirms that it:

- Checked the output against the project requirements.
- Executed and reviewed affected tests.
- Verified expected results independently.
- Can explain and modify the submitted work.
