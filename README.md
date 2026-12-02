# Sestertius - Budget Tracker

## Overview

The project is designed to help users keep a simple record of their finances through a text-based Java console menu. 

Made for COP-2800-4 Java Programming Final Project.

The current version records income and expenses during one run, summarizes spending by category, and compares current-month expenses with a monthly limit.

## Features

- Add income and expense transactions
- View transactions recorded during the current run
- Show total income, total expenses, and current balance
- Review expense totals by category
- Set a monthly spending limit and compare it with current-calendar-month expenses
- Validate menu choices, amounts, dates, and descriptions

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
└── README.md
```

`SALARY` is offered for income; the other categories are offered for expenses. `OTHER` can be used for either type.

## Requirements

- Java Development Kit (JDK)
- A terminal or Java IDE

## Compile and run

From the project root, compile the source files and run the lowercase `main` class:

```bash
javac src/*.java
java -cp src main
```

The source files do not declare a Java package. In a Java IDE, run the `main` class in `src/main.java`.

## Input rules

- Amounts must be greater than zero and have no more than two decimal places.
- Dates use the `YYYY-MM-DD` format.
- Descriptions cannot be blank.

## Data handling

Transactions and the monthly spending limit are stored in memory only. They are lost when the program exits; this version does not save data to a file or database.
