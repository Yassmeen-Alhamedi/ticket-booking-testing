
# AI Use Log

Complete this log for material AI assistance that influenced assessed code, tests, test data, models, or report analysis. Minor autocomplete, formatting, and grammar corrections do not require separate entries.

| Date | Tool | Purpose and prompt summary | Files or sections affected | How the output was checked | Decision |
|---|---|---|---|---|---|
| 2026-11-27 | ChatGPT | Assistance with understanding Milestone 1 requirements, discussing the BookingManager implementation, constructor dependency injection, request validation, total amount calculation, and drafting a successful booking test using JUnit 5 and Mockito. | BookingManager.java; BookingManagerSuccessfulBookingTest.java | The suggestions were compared with the official project requirements and the team's interface design. The team must execute the affected tests and independently verify the expected results before submission. | Modified |
| Date to confirm with Yassmeen | Claude | Used Claude to suggest the ISP characteristics and blocks, the pair-wise table, the coverage justification, and the wording of the limitation section. Yassmeen reviewed each section, recalculated the expected discounts by hand from the discount rules, checked all 15 feasible pairs, confirmed that the infeasible (NEW, 10 or more orders) pair was excluded, and corrected the discount cap explanation after teammate review. | docs/isp-model.md; Report Sections 5–8 | Yassmeen manually checked the discount calculations and pair coverage. A teammate reviewed the work and identified an error in the cap explanation, which was corrected. | Modified |
| December 2026 | ChatGPT | Assistance with extending BookingRequest for Milestone 2, integrating DiscountCalculator into BookingManager using constructor dependency injection, updating existing booking tests, and adding a discount integration test. | BookingRequest.java; BookingManager.java; BookingRequestTest.java; BookingManagerSuccessfulBookingTest.java; BookingManagerFailedPaymentTest.java; BookingManagerSoldOutTest.java; BookingManagerInvalidRequestTest.java; BookingManagerDiscountIntegrationTest.java | The implementation was checked against the discount rules and expected final payment amount. The recorded local Maven test run completed with 28 tests, 0 failures, 0 errors, and 0 skipped tests. | Modified |
| 2026-12-30 | ChatGPT | Assistance with reviewing and organizing the Milestone 2 report, contribution matrix, README, and AI use log, and checking the documented project details against the available repository information and recorded test results. | docs/MILESTONE1_REPORT.md; docs/templates/TEAM_CONTRIBUTION_MATRIX.md; README.md; AI_USE_LOG.md | Project descriptions, contribution records, ISP facts, and the recorded Maven test result were cross-checked. Team members must confirm their contribution statements and Yassmeen must confirm the Claude-use date. | Modified |

## Student responsibility

For every retained AI output, the team confirms that it:

- checked it against the project requirements;
- executed and reviewed affected tests;
- verified expected results independently; and
- can explain and modify the submitted work.

## Final review

- Confirm the Claude-use date with Yassmeen before submission.
- Ask each team member to review and confirm their contribution.
- Add any material AI assistance used by other team members, if applicable.
- Do not report unverified AI-generated output as tested or approved.
