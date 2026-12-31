# AI Use Log

Complete this log only for material AI assistance that influenced assessed code, tests, test data, models, or report analysis. Minor autocomplete, formatting, and grammar corrections do not require separate entries.

| Date | Tool | Purpose and prompt summary | Files or sections affected | How the output was checked | Decision |
|---|---|---|---|---|---|
| 2026-11-27 | ChatGPT (Nawal Hamza Alzagareet) | Assistance with understanding Milestone 1 requirements, discussing the BookingManager implementation, constructor dependency injection, request validation, total amount calculation, and drafting a successful booking test using JUnit 5 and Mockito. | BookingManager.java, BookingManagerSuccessfulBookingTest.java | Suggestions were compared with the official project requirements and the team's interface design. The affected tests were subsequently executed and reviewed. | Modified |
| November to December 2026 | Claude (Raghad Hussien Alsbehat) | Guidance on TDD, Mockito and Git; review of my DiscountCalculator draft (syntax and logic errors corrected); review of the teammates' ISP document and booking-integration diff; drafting of the cumulative report sections 1 to 9 (sections 5 to 8 from the verified ISP model); planning of the submission package. | DiscountCalculator.java, report sections 1 to 9, submission process | I ran mvn clean test after each change (28 tests, 0 failures); compared the code and the report with the discount rules and the project specification; checked the commit hashes in the report against the Git history. | Modified |
| December 2026 | Claude (Yassmeen Alhamedi) | Used Claude to suggest the ISP characteristics and blocks, the pair-wise table, the coverage justification, and the wording of the limitation section. | docs/isp-model.md, report sections 5 to 8 | I reviewed each section, recalculated the expected discounts by hand from the discount rules, checked that all 15 feasible pairs are covered, and confirmed that the infeasible (NEW, 10 or more orders) pair is excluded. A teammate's review found an error in the cap explanation, which I corrected. | Modified |
| 2026-12-26 | ChatGPT (Nawal Hamza Alzagareet) | Used ChatGPT to assist with extending the BookingRequest class for Milestone 2, integrating DiscountCalculator into BookingManager, updating the existing Milestone 1 tests to accommodate the new constructor parameters and discounted payment amounts, and developing the discount integration test. | BookingRequest.java, BookingManager.java, Milestone 1 booking tests, BookingManagerDiscountIntegrationTest.java | I reviewed the implementation against the project requirements, manually recalculated the expected discount (3,000 cents - 150 cents = 2,850 cents), and verified that the integration test checks that the payment gateway receives the discounted amount and that the saved booking contains the same amount. I also ran mvn clean test, which completed successfully with 28 tests, 0 failures, and 0 errors. | Modified |
| 2026-12-30 | ChatGPT (Nawal Hamza Alzagareet) | Used ChatGPT to review and organize my Milestone 2 report section, document my own contributions in the contribution matrix, update the README with the latest test results, and revise my AI Use Log. | docs/MILESTONE1_REPORT.md, docs/templates/TEAM_CONTRIBUTION_MATRIX.md, README.md, AI_USE_LOG.md | I checked the documentation against my implemented code, project files, Git commit history, and the latest Maven test output. | Modified |

## Student responsibility

For every retained output, confirm that the team:

- checked it against the project requirements;
- executed and reviewed affected tests;
- verified expected results independently; and
- can explain and modify the submitted work.