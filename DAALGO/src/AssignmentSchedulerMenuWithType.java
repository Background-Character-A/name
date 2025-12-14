import java.time.LocalDateTime;
import java.util.PriorityQueue;
import java.util.Scanner;

public class AssignmentSchedulerMenuWithType {

    // Class representing an activity (Project or Assignment)
    static class Activity implements Comparable<Activity> {
        String type; // Either "Project" or "Assignment"
        String title;
        LocalDateTime deadline;
        int priority; // 1 = High, 2 = Medium, 3 = Low

        public Activity(String type, String title, LocalDateTime deadline, int priority) {
            this.type = type;
            this.title = title;
            this.deadline = deadline;
            this.priority = priority;
        }

        @Override
        public int compareTo(Activity other) {
            if (this.deadline.equals(other.deadline)) {
                return Integer.compare(this.priority, other.priority);
            }
            return this.deadline.compareTo(other.deadline);
        }

        @Override
        public String toString() {
            return type + ": " + title +
                    ", Deadline: " + deadline +
                    ", Priority: " + (priority == 1 ? "High" : priority == 2 ? "Medium" : "Low");
        }
    }

    public static void main(String[] args) {
        PriorityQueue<Activity> activityQueue = new PriorityQueue<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nActivity Scheduler Menu:");
            System.out.println("1. Add Activity (Project or Assignment)");
            System.out.println("2. View All Activities");
            System.out.println("3. Process Next Activity");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Activity Type (Project/Assignment): ");
                    String type = scanner.nextLine().trim();
                    if (!type.equalsIgnoreCase("Project") && !type.equalsIgnoreCase("Assignment")) {
                        System.out.println("Invalid activity type. Please enter either 'Project' or 'Assignment'.");
                        break;
                    }

                    System.out.print("Enter Activity Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Deadline (YYYY-MM-DDTHH:MM): ");
                    String deadlineInput = scanner.nextLine();
                    LocalDateTime deadline;
                    try {
                        deadline = LocalDateTime.parse(deadlineInput);
                    } catch (Exception e) {
                        System.out.println("Invalid deadline format. Please use YYYY-MM-DDTHH:MM.");
                        break;
                    }

                    System.out.print("Enter Priority (1 = High, 2 = Medium, 3 = Low): ");
                    int priority;
                    try {
                        priority = Integer.parseInt(scanner.nextLine());
                        if (priority < 1 || priority > 3) {
                            throw new NumberFormatException();
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid priority. Please enter 1, 2, or 3.");
                        break;
                    }

                    activityQueue.add(new Activity(type, title, deadline, priority));
                    System.out.println("Activity added successfully!");
                    break;

                case 2:
                    if (activityQueue.isEmpty()) {
                        System.out.println("No activities in the queue.");
                    } else {
                        System.out.println("Activities:");
                        for (Activity activity : activityQueue) {
                            System.out.println(activity);
                        }
                    }
                    break;

                case 3:
                    if (activityQueue.isEmpty()) {
                        System.out.println("No activities to process.");
                    } else {
                        Activity nextActivity = activityQueue.poll();
                        System.out.println("Processing Activity: " + nextActivity);
                    }
                    break;

                case 4:
                    System.out.println("Exiting Activity Scheduler. Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}