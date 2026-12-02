/*
 * Crafted by the bare hands of therecanonlybeone :)
 *  --- Reads and validates values entered in the Sestertius Budget Tracker console. --- 
 * Disclaimer: Transaction data is temporary and is lost when the program exits.
 */
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/** Reads console input and repeats prompts until the user enters valid values. */
public class input_helper {
    private final Scanner scanner;

    public input_helper() {
        scanner = new Scanner(System.in);
    }

    /** Reads an integer within the supplied inclusive range. */
    public int readMenuChoice(String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= minimum && choice <= maximum) {
                    return choice;
                }
            } catch (NumberFormatException exception) {
                // Use the same message for non-numeric and out-of-range input.
            }
            System.out.println("Enter a whole number from " + minimum + " to " + maximum + ".");
        }
    }

    /** Reads a positive money amount with at most two digits after the decimal point. */
    public BigDecimal readPositiveAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                BigDecimal amount = new BigDecimal(input);
                if (amount.signum() > 0 && amount.stripTrailingZeros().scale() <= 2) {
                    return amount.setScale(2);
                }
                System.out.println("Enter an amount greater than zero with no more than two decimal places.");
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid number, such as 12.50.");
            }
        }
    }

    /** Reads a date in the ISO format YYYY-MM-DD. */
    public LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException exception) {
                System.out.println("Enter a valid date in YYYY-MM-DD format.");
            }
        }
    }

    /** Reads text after trimming it and rejecting an empty value. */
    public String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}