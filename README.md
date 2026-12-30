
# Software Testing – Ticket Booking System

## Project Overview

This project implements a Ticket Booking System using Java 17, Maven, JUnit 5, and Mockito.

The system supports ticket booking, request validation, payment processing, booking confirmation, and customer-based discounts.

## Milestone 1 – Booking Management

The booking workflow includes:

- Booking request validation.
- Event availability checking.
- Total ticket amount calculation.
- Payment processing.
- Saving successful bookings.
- Sending booking confirmations.

## Milestone 2 – Discount Integration

Milestone 2 extends the booking workflow with customer-based discounts.

### Customer Information

BookingRequest includes:

- `CustomerType`: NEW, REGULAR, or PREMIUM.
- `totalOrdersInLastYear`: number of customer orders.
- `subscribedToNewsletter`: newsletter subscription status.

### Discount Rules

DiscountCalculator applies the following rules:

- Base discount: 5%.
- Newsletter subscription bonus: 2%.
- REGULAR customer bonus: 3%.
- PREMIUM customer bonus: 5%.
- Loyalty bonus for 10 or more orders: 5%.
- Maximum discount: 15%.

Invalid inputs, including null customer types, negative order counts, and infeasible NEW customers with 10 or more orders, are rejected with IllegalArgumentException.

### Discounted Booking Amount

BookingManager calculates:

```text
subtotalInCents = ticketQuantity * pricePerTicketInCents

discountInCents = subtotalInCents * discountPercentage / 100

finalAmountInCents = subtotalInCents - discountInCents
```

Integer division is used when calculating the discount amount.

The final discounted amount is passed to IPaymentGateway and stored in the Booking.

## Testing

The project uses:

- JUnit 5 for automated testing.
- Mockito for test doubles and interaction verification.
- Parameterized tests for discount calculation.
- Focused tests for invalid inputs, infeasible combinations, and discount limits.
- A booking integration test verifying that the discounted amount reaches the payment gateway.

### Latest Recorded Test Run

The latest recorded local test run for the Milestone 2 booking integration was performed on December 26, 2026, using:

```bash
mvn test
```

- Tests run: 28
- Failures: 0
- Errors: 0
- Skipped: 0
- Result: BUILD SUCCESS

Note: JaCoCo reported that the execution data for IEventRepository did not match the current class. The coverage report should be regenerated from a clean build before final submission.

## Project Structure

- `src/main/java/edu/course/booking/` – Production classes.
- `src/test/java/edu/course/booking/` – Unit and integration tests.
- `docs/` – Reports, templates, and project guides.

## Requirements

- Java 17 or later.
- Maven 3.9 or later.
- Git.

## Running the Tests

Run all tests:

```bash
mvn clean test
```

Generate the JaCoCo coverage report:

```bash
mvn clean test jacoco:report
```

The HTML coverage report is generated at:

`target/site/jacoco/index.html`

## Development Workflow

The project follows Test-Driven Development:

1. Write a test.
2. Implement the required behavior.
3. Refactor while keeping tests passing.

All team members are responsible for reviewing and understanding the submitted code. AI-assisted contributions are documented in the AI Use Log.
