
# AI Use Log

Complete this log for material AI assistance that influenced assessed code, tests, test data, models, or report analysis. Minor autocomplete, formatting, and grammar corrections do not require separate entries.

| Date | Tool | Purpose and prompt summary | Files or sections affected | How the output was checked | Decision |
|---|---|---|---|---|---|
| 2026-11-27 | ChatGPT | Assistance with understanding Milestone 1 requirements, discussing the BookingManager implementation, constructor dependency injection, request validation, total amount calculation, and drafting a successful booking test using JUnit 5 and Mockito. | BookingManager.java; BookingManagerSuccessfulBookingTest.java | The suggestions were compared with the official project requirements and the team's interface design. The team must execute the affected tests and independently verify the expected results before submission. | Modified |
| 2026-12-26 | ChatGPT | Assistance with extending BookingRequest for Milestone 2, integrating DiscountCalculator into BookingManager using constructor dependency injection, updating existing booking tests, and adding a discount integration test. | BookingRequest.java; BookingManager.java; BookingRequestTest.java; BookingManagerSuccessfulBookingTest.java; BookingManagerFailedPaymentTest.java; BookingManagerSoldOutTest.java; BookingManagerInvalidRequestTest.java; BookingManagerDiscountIntegrationTest.java | The implementation was checked against the discount rules and expected final payment amount. The recorded local Maven test run completed with 28 tests, 0 failures, 0 errors, and 0 skipped tests. | Modified |

| 2026-12-30 | ChatGPT | Used ChatGPT to review and organize my Milestone 2 report section, document my own contributions in the contribution matrix, update the README with the latest test results, and revise my AI Use Log. | docs/MILESTONE1_REPORT.md; docs/templates/TEAM_CONTRIBUTION_MATRIX.md; README.md; AI_USE_LOG.md | I checked the documentation against my implemented code, project files, Git commit history, and the latest Maven test output. | Modified |

## Student responsibility

For every retained AI output, the team confirms that it:

- checked it against the project requirements;
- executed and reviewed affected tests;
- verified expected results independently; and
- can explain and modify the submitted work.

