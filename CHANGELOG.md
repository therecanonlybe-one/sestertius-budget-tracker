# Changelog

## Release v1.2.3

- Prepared Windows, Linux, and macOS release packages for running Sestertius from a terminal.
- Added platform-specific launch instructions and launchers for the cross-platform Java JAR.
- Updated release documentation to identify Java 11 or newer as the minimum runtime requirement.
- Added a distributable JAR manifest so the application can be started with `java -jar sestertius-budget-tracker-v1.2.3.jar`.
## Initial Commit (v.1.1)

- Added a console menu for adding income and expenses, viewing transactions, and accessing budget summaries.
- Added income and expense transactions with category selection and validation.
- Added overall totals, expense totals by category, and a current-calendar-month spending limit comparison.
- Validated menu choices, positive amounts, dates, descriptions, and transaction type/category combinations.
- Kept transactions and the monthly spending limit in memory only; data is lost when the program exits.

## Implemented updates (v.1.2)

- Enhanced the budget summary with current-calendar-month expenses, the monthly expense limit, and remaining funds or the over-limit amount, including clear output when no limit is set.
- Added a decorated, randomly selected multilingual farewell when exiting. In use, the program was reported to still show the default v.1.1 "Goodbye." message instead of the selected farewell.
- Added console clearing after a valid menu choice in terminals that support ANSI escape codes.

## Patch update (v.1.2.1; patches v.1.2)

- Clarified the budget summary labels to identify the monthly expense limit and remaining funds.
- Fixed summary output for spending exactly at the monthly limit, which now clearly states that the limit has been reached.
- Improved the empty-budget summary by explicitly reporting when no transactions have been recorded.
- (Hopefully) Addressed a bug in which the default v.1.1 "Goodbye." message continued to appear instead of the multilingual exit "Farewell" message.

## Quality-of-life updates (v.1.2.2)

- Added an ASCII logo above the main menu.
- Updated exit messages to display the selected farewell with its language and English equivalent; "Goodbye..." remains a possible randomized English selection, alongside five fictional-language options.
- Confirmed a bug in which the default v.1.1 "Goodbye." was indeed addressed and patched.