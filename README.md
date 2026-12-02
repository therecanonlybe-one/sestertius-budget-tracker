<table align="center">
<tr>
<td align="center">


```text
.-------.     ### ### ### ### ### ##. ### ### #.# ###     .-------.
/ .-----. \    #.. #.. #.. .#. #.. #.# .#. .#. #.# #..    / .-----. \
| |  ***  | |   ### ##. ### .#. ##. ##. .#. .#. #.# ###   | |  ***  | |
\ '-----' /    ..# #.. ..# .#. #.. #.# .#. .#. #.# ..#    \ '-----' /
'-------'     ### ### ### .#. ### #.# .#. ### ### ###     '-------'

B   U   D   G   E   T      T   R   A   C   K   E   R
```

</td>
</tr>
</table>

## Overview

The project is designed to help users keep a simple record of their finances through a text-based Java console menu. 

Made for COP-2800-4 Java Programming Final Project.

The current version records income and expenses during one run, summarizes spending by category, and compares current-calendar-month expenses with a monthly spending limit. Transaction data is kept in memory only and is lost when the program exits.

## Features

- Add income and expense transactions.
- View transactions recorded during the current run.
- Shows total income, total expenses, current balance, current-calendar-month expenses, the monthly expense limit, and remaining funds or the amount over the limit.
- Review expense totals by category.
- Set a monthly spending limit and compare it with current-calendar-month expenses.
- Validate menu choices, amounts, dates, and descriptions.
- Displays an ASCII logo above the menu.
- Shows a randomly selected multilingual farewell, with its language and English meaning, when exiting.

## Project structure

```text
sestertius/
├── src/
│   ├── main.java             # Menu and application loop
│   ├── input_helper.java     # Reads and validates console input
│   ├── budget_tracker.java   # Stores transactions and calculates totals
│   ├── transaction.java      # Represents one income or expense
│   ├── transaction_type.java # INCOME or EXPENSE
│   └── category.java         # FOOD, TRANSPORT, BILLS, ENTERTAINMENT, SALARY, OTHER
├── .gitignore
├── README.md
└── CHANGELOG.md
```

`SALARY` is offered for income; the other categories are offered for expenses. `OTHER` can be used for either type.

## Requirements

- Java Development Kit (JDK)
- A terminal or Java IDE

## Compile and run

From the project root, compile the source files and run the lowercase `main` class:

```bash
javac -d out src/*.java
java -cp out main
```

The source files do not declare a Java package. In a Java IDE, run the `main` class in `src/main.java`.

## Input rules

- Amounts must be greater than zero and have no more than two decimal places.
- Dates use the `YYYY-MM-DD` format.
- Descriptions cannot be blank.
- Income and expense transactions must use categories valid for their transaction type.

## Budget summary

The budget summary reports overall income, expenses, and balance, as well as expenses dated in the current calendar month. When a monthly expense limit is set, it shows remaining funds, reports when spending is exactly at the limit, or shows how much spending is over the limit. If no limit is set, the summary says so.

After a valid menu choice is entered, Sestertius clears the visible console using ANSI escape codes. This works in terminals with ANSI support; some IDE consoles may show the output without clearing.

## Exit message

Exiting displays one randomly selected farewell from a dozen or more languages in a simple fancy spanshy ASCII-style box. Each farewell is shown with its language and English equivalent.

## Data handling

Transactions and the monthly spending limit are stored in memory only. They are lost when the program exits; this version does not save data to a file or database.
