import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class AssSched {

    static class Activity {
        String name;
        String type;
        String description;
        LocalDate deadline;

        public Activity(String name, String type, String description, LocalDate deadline) {
            this.name = name;
            this.type = type;
            this.description = description;
            this.deadline = deadline;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", Type: " + type + ", Description: " + description + ", Deadline: " + deadline;
        }
    }

    private static ArrayList<Activity> activities = new ArrayList<>();
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("[Activities]");
            System.out.println("-----------------");
            System.out.println("1. Add Activities");
            System.out.println("2. Edit Activities");
            System.out.println("3. View Activities");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addActivity(scanner);
                    break;
                case 2:
                    editActivity(scanner);
                    break;
                case 3:
                    viewActivities();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            removeExpiredActivities();
        }
    }

    private static void addActivity(Scanner scanner) {
        System.out.print("Name of Activity: ");
        String name = scanner.nextLine();

        System.out.print("Type of Activity (1 for assignment, 2 for project): ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        String type = (typeChoice == 1) ? "Assignment" : "Project";

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Deadline (yyyy-MM-dd): ");
        String deadlineInput = scanner.nextLine();
        LocalDate deadline = LocalDate.parse(deadlineInput, DATE_FORMAT);

        activities.add(new Activity(name, type, description, deadline));
        sortActivitiesByDeadline();
        System.out.println("Activity added successfully!");
    }

    private static void editActivity(Scanner scanner) {
        if (activities.isEmpty()) {
            System.out.println("No activities to edit.");
            return;
        }

        viewActivities();
        System.out.print("Enter the index of the activity to edit (1 to " + activities.size() + "): ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // Consume newline

        if (index < 0 || index >= activities.size()) {
            System.out.println("Invalid index.");
            return;
        }

        Activity activity = activities.get(index);

        System.out.print("New Name of Activity (leave blank to keep current): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            activity.name = newName;
        }

        System.out.print("New Type of Activity (1 for assignment, 2 for project, leave blank to keep current): ");
        String newTypeInput = scanner.nextLine();
        if (!newTypeInput.isEmpty()) {
            int newTypeChoice = Integer.parseInt(newTypeInput);
            activity.type = (newTypeChoice == 1) ? "Assignment" : "Project";
        }

        System.out.print("New Description (leave blank to keep current): ");
        String newDescription = scanner.nextLine();
        if (!newDescription.isEmpty()) {
            activity.description = newDescription;
        }

        System.out.print("New Deadline (yyyy-MM-dd, leave blank to keep current): ");
        String newDeadlineInput = scanner.nextLine();
        if (!newDeadlineInput.isEmpty()) {
            activity.deadline = LocalDate.parse(newDeadlineInput, DATE_FORMAT);
        }

        sortActivitiesByDeadline();
        System.out.println("Activity updated successfully!");
    }

    private static void viewActivities() {
        if (activities.isEmpty()) {
            System.out.println("No activities available.");
            return;
        }

        System.out.println("Activities:");
        for (int i = 0; i < activities.size(); i++) {
            Activity activity = activities.get(i);
            System.out.println((i + 1) + ". " + activity);

            long daysUntilDeadline = ChronoUnit.DAYS.between(LocalDate.now(), activity.deadline);
            if (daysUntilDeadline <= 5 && daysUntilDeadline > 0) {
                System.out.println("   [Reminder] Deadline is in " + daysUntilDeadline + " days!");
            }
        }
    }

    private static void sortActivitiesByDeadline() {
        Collections.sort(activities, Comparator.comparing(activity -> activity.deadline));
    }

    private static void removeExpiredActivities() {
        LocalDate today = LocalDate.now();
        activities.removeIf(activity -> activity.deadline.isBefore(today));
    }
}