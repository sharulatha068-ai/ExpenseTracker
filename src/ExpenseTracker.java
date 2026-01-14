import java.io.*;
import java.util.*;

public class ExpenseTracker {

    static final String FILE_NAME = "expenses.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Expense Tracker ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View Summary");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addExpense(sc);
                    break;
                case 2:
                    showSummary();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 3);

        sc.close();
    }

    static void addExpense(Scanner sc) {
        try {
            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter category: ");
            String category = sc.nextLine();

            System.out.print("Enter date (dd-mm-yyyy): ");
            String date = sc.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(amount + "," + category + "," + date + "\n");
            fw.close();

            System.out.println("Expense saved.");

        } catch (IOException e) {
            System.out.println("Error saving expense.");
        }
    }

    static void showSummary() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No expenses found.");
            return;
        }

        double total = 0;
        HashMap<String, Double> categoryMap = new HashMap<>();

        try {
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                double amount = Double.parseDouble(data[0]);
                String category = data[1];

                total += amount;
                categoryMap.put(category,
                        categoryMap.getOrDefault(category, 0.0) + amount);
            }

            fileScanner.close();

            System.out.println("\n--- Expense Summary ---");
            System.out.println("Total Spent: " + total);

            for (String cat : categoryMap.keySet()) {
                System.out.println(cat + ": " + categoryMap.get(cat));
            }

        } catch (Exception e) {
            System.out.println("Error reading expenses.");
        }
    }
}



