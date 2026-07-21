import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> tasks = new ArrayList<>();

        int choice;

        System.out.println("====== TO-DO LIST (WEEK 8&9) ======");

        // Allow user to enter 3 tasks
        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter Task " + i + ": ");

            String task = scanner.nextLine();

            tasks.add(task);
        }

        // Display tasks
        System.out.println("\nYOUR TASKS:");

        for (int i = 0; i < tasks.size(); i++) {

            System.out.println((i + 1) + ". " + tasks.get(i));
        }

        // Save tasks to file
        try {

            java.io.PrintWriter writer =
                    new java.io.PrintWriter("task.txt");

            for (String t : tasks) {
                writer.println(t);
            }

            writer.close();

            System.out.println("\nTasks saved successfully.");

        } catch (Exception e) {

            System.out.println("Error saving tasks: " + e.getMessage());
        }

        // Read tasks from file
        System.out.println("\n------ TASKS LOADED FROM FILE ------");

        try {

            java.io.BufferedReader reader =
                    new java.io.BufferedReader(
                            new java.io.FileReader("task.txt"));

            String line;
            int count = 1;

            while ((line = reader.readLine()) != null) {

                System.out.println(count + ". " + line);

                count++;
            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Error reading tasks: " + e.getMessage());
        }

        scanner.close();
    }
}