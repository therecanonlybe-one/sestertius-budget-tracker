/*
 * Crafted by the bare hands of therecanonlybeone :)
 *  --- Runs the Sestertius Budget Tracker menu and handles the user's choices --- .
 * Disclaimer: Transaction data is temporary and is lost when the program exits.
 */
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/** Starts Sestertius Budget Tracker and coordinates the menu and console input. */
public class main {
    private static final String[] FAREWELLS = {
        "Goodbye...",
        "Adios...",
        "Au revoir...",
        "Auf Wiedersehen...",
        "Arrivederci...",
        "Adeus...",
        "Tot ziens...",
        "Hej da...",
        "Ha det...",
        "Farvel...",
        "Nakemiin...",
        "Hwyl fawr...",
        "Do widzenia...",
        "Na shledanou...",
        "Dovidenia...",
        "Viszontlatasra...",
        "La revedere...",
        "Agur...",
        "Do svidaniya...",
        "Do pobachennya...",
        "Hoscakal...",
        "Ma as salama...",
        "Lehitraot...",
        "Alvida...",
        "Biday...",
        "Sayonara...",
        "Annyeong...",
        "Zai jian...",
        "Kwaheri...",
        "Vale..."
    };

    private static final String[] FAREWELL_LANGUAGES = {
        "English",
        "Spanish",
        "French",
        "German",
        "Italian",
        "Portuguese",
        "Dutch",
        "Swedish",
        "Norwegian",
        "Danish",
        "Finnish",
        "Welsh",
        "Polish",
        "Czech",
        "Slovak",
        "Hungarian",
        "Romanian",
        "Basque",
        "Russian",
        "Ukrainian",
        "Turkish",
        "Arabic",
        "Hebrew",
        "Hindi/Urdu",
        "Bengali",
        "Japanese",
        "Korean",
        "Mandarin",
        "Swahili",
        "Latin"
    };

    private static final String[] FICTIONAL_FAREWELLS = {
        "Namarie...",
        "Geros ilas...",
        "Navaer...",
        "Me jewz ku...",
        "Hayalovay..."
    };

    private static final String[] FICTIONAL_LANGUAGES = {
        "Quenya",
        "High Valyrian",
        "Sindarin",
        "Huttese",
        "Na'vi"
    };

    private static final String[] FICTIONAL_MEANINGS = {
        "Farewell",
        "Goodbye",
        "Farewell",
        "Goodbye",
        "Bye!"
    };



    private static final category[] INCOME_CATEGORIES = {category.SALARY, category.OTHER};
    private static final category[] EXPENSE_CATEGORIES = {
        category.FOOD,
        category.TRANSPORT,
        category.BILLS,
        category.ENTERTAINMENT,
        category.OTHER
    };

    public static void main(String[] args) {
        budget_tracker tracker = new budget_tracker();
        input_helper input = new input_helper();
        boolean running = true;

        while (running) {
            showLogo();
            showMenu();
            int choice = input.readMenuChoice("Choose an option: ", 1, 8);
            clearConsole();
            switch (choice) {
                case 1:
                    addTransaction(tracker, input, transaction_type.INCOME);
                    break;
                case 2:
                    addTransaction(tracker, input, transaction_type.EXPENSE);
                    break;
                case 3:
                    showTransactions(tracker);
                    break;
                case 4:
                    showSummary(tracker);
                    break;
                case 5:
                    showExpensesByCategory(tracker);
                    break;
                case 6:
                    setMonthlySpendingLimit(tracker, input);
                    break;
                case 7:
                    compareMonthlySpendingLimit(tracker);
                    break;
                case 8:
                    running = false;
                    showFarewell();
                    break;
                default:
                    System.out.println("That menu option is not available.");
            }
            System.out.println();
        }
    }
    /** Prints the Sestertius Budget Tracker logo. */
    private static void showLogo() {
        System.out.println("  .-------.     ### ### ### ### ### ##. ### ### #.# ###     .-------.");
        System.out.println(" / .-----. \\    #.. #.. #.. .#. #.. #.# .#. .#. #.# #..    / .-----. \\");
        System.out.println("| |  ***  | |   ### ##. ### .#. ##. ##. .#. .#. #.# ###   | |  ***  | |");
        System.out.println(" \\ '-----' /    ..# #.. ..# .#. #.. #.# .#. .#. #.# ..#    \\ '-----' /");
        System.out.println("  '-------'     ### ### ### .#. ### #.# .#. ### ### ###     '-------'");
        System.out.println();
        System.out.println("                      B U D G E T  T R A C K E R");
        System.out.println();
    }

    /** Prints the available actions. */
    private static void showMenu() {
        System.out.println("1. Add income");
        System.out.println("2. Add expense");
        System.out.println("3. View all transactions");
        System.out.println("4. Show budget summary");
        System.out.println("5. Show expenses by category");
        System.out.println("6. Set monthly spending limit");
        System.out.println("7. Compare this month's expenses with the limit");
        System.out.println("8. Exit");
    }

    /** Clears the visible console in terminals that support ANSI escape codes. */
    private static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /** Collects a transaction's details and adds it to the tracker. */
    private static void addTransaction(budget_tracker tracker, input_helper input, transaction_type type) {
        category[] categories = type == transaction_type.INCOME ? INCOME_CATEGORIES : EXPENSE_CATEGORIES;
        category selectedCategory = chooseCategory(input, categories);
        BigDecimal amount = input.readPositiveAmount("Amount: $");
        LocalDate date = input.readDate("Date (YYYY-MM-DD): ");
        String description = input.readNonEmptyText("Description: ");

        tracker.addTransaction(new transaction(amount, type, selectedCategory, date, description));
        System.out.println("Transaction added.");
    }

    /** Displays valid categories for this transaction type and reads a selection. */
    private static category chooseCategory(input_helper input, category[] categories) {
        System.out.println("Choose a category:");
        for (int index = 0; index < categories.length; index++) {
            System.out.println((index + 1) + ". " + categories[index]);
        }
        int choice = input.readMenuChoice("Category: ", 1, categories.length);
        return categories[choice - 1];
    }

    /** Lists every transaction recorded during this run. */
    private static void showTransactions(budget_tracker tracker) {
        if (tracker.getTransactions().isEmpty()) {
            System.out.println("No transactions have been recorded.");
            return;
        }

        for (transaction transaction : tracker.getTransactions()) {
            System.out.println(transaction.getDate() + " | " + transaction.getType() + " | "
                    + transaction.getCategory() + " | $" + formatMoney(transaction.getAmount()) + " | "
                    + transaction.getDescription());
        }
    }

    /** Prints the overall income, expense, and balance totals. */
    private static void showSummary(budget_tracker tracker) {
        if (tracker.getTransactions().isEmpty()) {
            System.out.println("No transactions have been recorded.");
        }
        System.out.println("Total income:   $" + formatMoney(tracker.getTotalIncome()));
        System.out.println("Total expenses: $" + formatMoney(tracker.getTotalExpenses()));
        System.out.println("Current balance: $" + formatMoney(tracker.getBalance()));
        showMonthlySpendingDetails(tracker);
    }

    /** Prints expense totals for each category. */
    private static void showExpensesByCategory(budget_tracker tracker) {
        if (tracker.getTotalExpenses().signum() == 0) {
            System.out.println("No expenses have been recorded.");
            return;
        }

        Map<category, BigDecimal> totals = tracker.getExpensesByCategory();
        for (Map.Entry<category, BigDecimal> entry : totals.entrySet()) {
            System.out.println(entry.getKey() + ": $" + formatMoney(entry.getValue()));
        }
    }

    /** Reads and stores a new monthly spending limit. */
    private static void setMonthlySpendingLimit(budget_tracker tracker, input_helper input) {
        BigDecimal limit = input.readPositiveAmount("Monthly spending limit: $");
        tracker.setMonthlySpendingLimit(limit);
        System.out.println("Monthly spending limit set to $" + formatMoney(limit) + ".");
    }

    /** Compares current_calendar_month expenses with the stored limit. */
    private static void compareMonthlySpendingLimit(budget_tracker tracker) {
        if (!tracker.hasMonthlySpendingLimit()) {
            System.out.println("Set a monthly spending limit first.");
            return;
        }

        showMonthlySpendingDetails(tracker);
    }

    /** Displays current_month expenses and, when set, their status against the limit. */
    private static void showMonthlySpendingDetails(budget_tracker tracker) {
        BigDecimal spent = tracker.getCurrentMonthExpenses();
        System.out.println("This month's expenses: $" + formatMoney(spent));
        if (!tracker.hasMonthlySpendingLimit()) {
            System.out.println("Monthly expense limit: Not set.");
            return;
        }

        BigDecimal limit = tracker.getMonthlySpendingLimit();
        System.out.println("Monthly expense limit: $" + formatMoney(limit));
        if (spent.compareTo(limit) > 0) {
            System.out.println("Over limit by: $" + formatMoney(spent.subtract(limit)));
        } else if (spent.compareTo(limit) == 0) {
            System.out.println("Spending is exactly at the monthly limit.");
        } else {
            System.out.println("Remaining funds: $" + formatMoney(limit.subtract(spent)));
        }
    }

    /** Prints a randomly selected farewell with its language in a console box. */
    private static void showFarewell() {
        int totalFarewells = FAREWELLS.length + FICTIONAL_FAREWELLS.length;
        int index = ThreadLocalRandom.current().nextInt(totalFarewells);

        String farewell;
        String language;
        String meaning;

        if (index < FAREWELLS.length) {
            farewell = FAREWELLS[index];
            language = FAREWELL_LANGUAGES[index];
            meaning = "Farewell...";
        } else {
            int fictionalIndex = index - FAREWELLS.length;
            farewell = FICTIONAL_FAREWELLS[fictionalIndex];
            language = FICTIONAL_LANGUAGES[fictionalIndex];
            meaning = FICTIONAL_MEANINGS[fictionalIndex];
        }

        String message = farewell + " (that's \"" + meaning + "\" in " + language + "!)";

        String border = "+";
        for (int count = 0; count < message.length() + 2; count++) {
            border += "-";
        }
        border += "+";

        System.out.println(border);
        System.out.println("| " + message + " |");
        System.out.println(border);
    }

    /** Formats a money value to exactly two decimal places. */
    private static String formatMoney(BigDecimal amount) {
        return amount.setScale(2).toPlainString();
    }
}