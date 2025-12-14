import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class wassched {

    // Inner class to represent an Activity
    static class Activity {
        String name;
        int type; // 1 for assignment, 2 for project
        String description;
        LocalDate deadline;

        public Activity(String name, int type, String description, LocalDate deadline) {
            this.name = name;
            this.type = type;
            this.description = description;
            this.deadline = deadline;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", Type: " + (type == 1 ? "Assignment" : "Project") +
                   ", Description: " + description + ", Deadline: " + deadline;
        }
    }

    // List to store all activities
    private List<Activity> activities = new ArrayList<>();

    // Add a new activity
    public void addActivity(String name, int type, String description, LocalDate deadline) {
        activities.add(new Activity(name, type, description, deadline));
    }

    // Edit an existing activity by its index
    public void editActivity(int index, String name, int type, String description, LocalDate deadline) {
        if (index >= 0 && index < activities.size()) {
            activities.set(index, new Activity(name, type, description, deadline));
        } else {
            System.out.println("Invalid activity index.");
        }
    }

    // Display all activities sorted by deadline
    public void displayActivities() {
        // Automatically remove expired activities before displaying
        removeExpiredActivities();

        if (activities.isEmpty()) {
            System.out.println("No activities available.");
        } else {
            // Sort activities by deadline
            Collections.sort(activities, Comparator.comparing(activity -> activity.deadline));

            for (int i = 0; i < activities.size(); i++) {
                Activity activity = activities.get(i);
                System.out.println((i + 1) + ". " + activity);

                // Highlight activities expiring within 5 days
                if (!activity.deadline.isBefore(LocalDate.now()) &&
                    activity.deadline.minusDays(5).isBefore(LocalDate.now())) {
                    System.out.println("   [Warning: This activity is nearing the deadline!]");
                }
            }
        }
    }

    // Automatically remove activities with deadlines in the past
    public void removeExpiredActivities() {
        LocalDate today = LocalDate.now();
        Iterator<Activity> iterator = activities.iterator();
        while (iterator.hasNext()) {
            Activity activity = iterator.next();
            if (activity.deadline.isBefore(today)) {
                System.out.println("Removing expired activity: " + activity.name);
                iterator.remove();
            }
        }
    }

    // Interactive menu for user input
    public void menu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n[Assignment Scheduler]");
            System.out.println("1. Add activity");
            System.out.println("2. Edit activity");
            System.out.println("3. View activities (sorted by deadline)");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Name of Activity: ");
                    String name = scanner.nextLine();
                    System.out.print("Type of Activity (1 for assignment, 2 for project): ");
                    int type = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Description: ");
                    String description = scanner.nextLine();
                    System.out.print("Deadline (YYYY-MM-DD): ");
                    try {
                        LocalDate deadline = LocalDate.parse(scanner.nextLine());
                        addActivity(name, type, description, deadline);
                        System.out.println("Activity added successfully.");
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Please try again.");
                    }
                    break;

                case 2:
                    displayActivities();
                    System.out.print("Enter the activity number to edit: ");
                    int index = scanner.nextInt() - 1;
                    scanner.nextLine(); // Consume newline
                    System.out.print("New Name of Activity: ");
                    String newName = scanner.nextLine();
                    System.out.print("New Type of Activity (1 for assignment, 2 for project): ");
                    int newType = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    System.out.print("New Description: ");
                    String newDescription = scanner.nextLine();
                    System.out.print("New Deadline (YYYY-MM-DD): ");
                    try {
                        LocalDate newDeadline = LocalDate.parse(scanner.nextLine());
                        editActivity(index, newName, newType, newDescription, newDeadline);
                        System.out.println("Activity edited successfully.");
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Please try again.");
                    }
                    break;

                case 3:
                    System.out.println("\n[All Activities]");
                    displayActivities();
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Main method to start the program
    public static void main(String[] args) {
        wassched scheduler = new wassched();
        scheduler.menu();
    }
}