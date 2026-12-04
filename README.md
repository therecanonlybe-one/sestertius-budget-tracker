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

# Latest (v.2.0.0) 

The project was at first, designed as a way to help users keep a simple record of their finances through a text-based Java console menu.

From v1.2.3 (legacy) and up, the program will be a feature-complete desktop executable, with an optional web interface.

Initial version v1.2.3 (legacy) made for COP-2800-4 Java Programming Final Project.

The current version records income and expenses during one run, summarizes spending by category, and compares current expenses with a monthly spending limit. 

Disclaimer: Transaction data is kept in memory only and is lost when the program exits.

### Features (latest)

The following features describe the planned privacy-focused upgrade and are not available in the legacy v1.2.3 release.

- Improved UI/UX experience i.e.,desktop interface with a budget dashboard.
- Add, edit, delete, sort, search, and filter transactions.
- Persist transactions and monthly budget settings locally across sessions.
- View monthly totals, category summaries, spending trends, and budget status.
- Set category-specific budgets and savings goals.
- Split a transaction across multiple categories.
- Create recurring-transaction reminders.
- Import and export CSV files. Import includes a preview and duplicate checks; export uses a user-selected location.
- Optional encrypted local storage and user-controlled manual backups.
- Controls to export or delete local data.
- Local-first operation with no account requirement, telemetry, or automatic cloud sync.
- Optional exchange-rate lookup through a configurable API. It sends only the currency codes needed for a rate request (no transaction details) and is not bank-account syncing.
- Clear validation and error handling; core budgeting features work offline.
 
### Requirements (latest)
### Installation (latest)
### Usage (latest)

---

## Legacy (v.1.2.3)

The current legacy release (v1.2.3) is a console application. Transaction data and the monthly spending limit are held in memory and are lost when the program exits.

### Features (legacy)

- Add income and expense transactions.
- View transactions recorded during the current run.
- Shows total income, total expenses, current balance, current-calendar-month expenses, the monthly expense limit, and remaining funds or the amount over the limit.
- Review expense totals by category.
- Set a monthly spending limit and compare it with current-calendar-month expenses.
- Validate menu choices, amounts, dates, and descriptions.
- Displays an ASCII logo above the menu.
- Shows a randomly selected multilingual farewell, with its language and English meaning, when exiting.

### Usage (legacy)

Choose an option from the menu and follow the prompts. To record an expense, select 2, choose a category, then enter the amount, date, and description.

- Amounts must be greater than zero and have no more than two decimal places, such as 12.50.
- Dates must be valid and use YYYY-MM-DD format, such as 2025-03-14.
- Descriptions cannot be blank.
- Income is categorized as SALARY or OTHER. Expenses can be categorized as FOOD, TRANSPORT, BILLS, ENTERTAINMENT, or OTHER.
- Monthly spending limits must also be positive amounts with no more than two decimal places.

Example expense: Select 2 → choose FOOD → enter 12.50 → enter 2025-03-14 → enter Lunch.

#### Requirements (legacy)

- Java Runtime Environment (JRE) or Java Development Kit (JDK) 11 or newer
- A terminal or Java IDE

#### Installation (legacy)

Download the archive for your operating system from the v1.2.3 release and extract it. Each archive contains `sestertius-budget-tracker-v1.2.3.jar` plus launch scripts for that platform.

#### Windows (legacy)

PowerShell:

```powershell
cd sestertius-budget-tracker-v1.2.3-windows
.\run-sestertius-budget-tracker-v1.2.3.ps1
```

Command Prompt:

```bat
cd sestertius-budget-tracker-v1.2.3-windows
run-sestertius-budget-tracker-v1.2.3.bat
```

You can also run the JAR directly:

```powershell
java -jar sestertius-budget-tracker-v1.2.3.jar
```

#### Linux (legacy)

```bash
cd sestertius-budget-tracker-v1.2.3-linux
chmod +x run-sestertius-budget-tracker-v1.2.3.sh
./run-sestertius-budget-tracker-v1.2.3.sh
```

You can also run the JAR directly:

```bash
java -jar sestertius-budget-tracker-v1.2.3.jar
```

#### macOS (legacy)

```bash
cd sestertius-budget-tracker-v1.2.3-macos
chmod +x run-sestertius-budget-tracker-v1.2.3.sh
./run-sestertius-budget-tracker-v1.2.3.sh
```

You can also run the JAR directly:

```bash
java -jar sestertius-budget-tracker-v1.2.3.jar
```

To verify Java is available before launch, run `java -version`. If Java is not installed, install JDK 11 or newer (a JRE is sufficient for the downloaded JAR).

### Build/Compile (legacy)

From the project root:

```bash
javac -d out src/*.java
jar cfe sestertius-budget-tracker-v1.2.3.jar main -C out .
java -jar sestertius-budget-tracker-v1.2.3.jar
```

The source files do not declare a Java package. In a Java IDE, run the `main` class in `src/main.java`.
