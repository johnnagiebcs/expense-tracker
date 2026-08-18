import java.util.ArrayList;
import java.util.Scanner;

class Expense {

    private String title;
    private String category;
    private double amount;

    public Expense(String title, String category, double amount) {
        this.title = title;
        this.category = category;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public void displayExpense() {
        System.out.println("----------------------------");
        System.out.println("Title: " + title);
        System.out.println("Category: " + category);
        System.out.println("Amount: $" + amount);
    }
}

public class Main {

    public static double calculateTotal(ArrayList<Expense> expenses) {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    public static double calculateCategoryTotal(
            ArrayList<Expense> expenses,
            String category) {

        double total = 0;

        for (Expense expense : expenses) {

            if (expense.getCategory().equalsIgnoreCase(category)) {
                total += expense.getAmount();
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Expense> expenses = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== Expense Tracker =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Display Expenses");
            System.out.println("3. Show Total Expenses");
            System.out.println("4. Show Category Total");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Title: ");
                    String title = input.nextLine();

                    System.out.print("Enter Category: ");
                    String category = input.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = input.nextDouble();

                    if (amount <= 0) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    expenses.add(
                            new Expense(
                                    title,
                                    category,
                                    amount
                            )
                    );

                    System.out.println(
                            "Expense added successfully."
                    );

                    break;

                case 2:

                    if (expenses.isEmpty()) {
                        System.out.println(
                                "No expenses available."
                        );
                    } else {

                        for (Expense expense : expenses) {
                            expense.displayExpense();
                        }
                    }

                    break;

                case 3:

                    System.out.println(
                            "Total Expenses: $" +
                                    calculateTotal(expenses)
                    );

                    break;

                case 4:

                    System.out.print(
                            "Enter Category: "
                    );

                    String searchCategory =
                            input.nextLine();

                    double categoryTotal =
                            calculateCategoryTotal(
                                    expenses,
                                    searchCategory
                            );

                    System.out.println(
                            "Total for " +
                                    searchCategory +
                                    ": $" +
                                    categoryTotal
                    );

                    break;

                case 5:

                    System.out.println(
                            "Thank you for using Expense Tracker."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice."
                    );
            }

        } while (choice != 5);

        input.close();
    }
}