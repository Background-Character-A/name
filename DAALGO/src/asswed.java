import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.PriorityQueue;
import java.util.Scanner;

public class asswed
{
    static class Activity implements Comparable<Activity> 
    {
        String name;
        String type;
        String description;
        LocalDate deadline;

        public Activity(String name, String type, String description, LocalDate deadline) 
        {
            this.name = name;
            this.type = type;
            this.description = description;
            this.deadline = deadline;
        }

        @Override
        public int compareTo(Activity other) 
        {
            return this.deadline.compareTo(other.deadline);
        }

        @Override
        public String toString() 
        {
            return "Name: " + name + "\nType: " + type + "\nDescription: " + description + "\nDeadline: " + deadline+ "\n------------------";
        }
    }

    private static PriorityQueue<Activity> activities = new PriorityQueue<>();
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("[Activities Here!]");
            removeOverdueActivities();
            displayActivities();
            System.out.println("Options:");
            System.out.println("1. Add Activities");
            System.out.println("2. Edit Activities");
            System.out.println("3. Exit");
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
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addActivity(Scanner scanner) 
    {
        System.out.print("Name of Activity: ");
        String name = scanner.nextLine();
        System.out.print("Type of Activity (1 for assignment, 2 for project): ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        String type = (typeChoice == 1) ? "Assignment" : "Project";
        System.out.print("Description: ");
        String description = scanner.nextLine();
        System.out.print("Deadline (yyyy-MM-dd): ");
        LocalDate deadline = LocalDate.parse(scanner.nextLine(), formatter);
        activities.add(new Activity(name, type, description, deadline));
        System.out.println("Activity added successfully!\n");
    }

    private static void editActivity(Scanner scanner) 
    {
        System.out.print("Name to edit: ");
        String name = scanner.next();
        Activity toEdit = activities.stream().filter(a -> a.name.equalsIgnoreCase(name)).findFirst().orElse(null);
        if (toEdit == null) 
        { 
            System.out.println("Activity not found.\n");
            return; 
        }
        activities.remove(toEdit);
        addActivity(scanner); // Reuse addActivity for new details
    }

    private static void removeOverdueActivities() 
    {
        LocalDate today = LocalDate.now();
        while (!activities.isEmpty() && (activities.peek().deadline.isBefore(today) || activities.peek().deadline.isEqual(today))) 
        {
            activities.poll();
        }
    }

    private static void displayActivities()
     {
        LocalDate today = LocalDate.now();
        if (activities.isEmpty()) {
            System.out.println("No activities available.");
        } else {
            for (Activity activity : activities) 
            {
                if (activity.deadline.minusDays(5).isBefore(today) && activity.deadline.isAfter(today)) 
                {
                    System.out.println("[Reminder] Activity '" + activity.name + "' is due in 5 days or less!");
                }
                System.out.println(activity);
            }
        }
    }
}