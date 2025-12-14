public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    AssignmentScheduler scheduler = new AssignmentScheduler();
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    while (true) {
        // Check for deadlines within 5 days
        Date now = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(now);
        calendar.add(Calendar.DAY_OF_YEAR, 5); // Check for deadlines within 5 days
        Date fiveDaysFromNow = calendar.getTime();

        for (Activity activity : scheduler.activities) {
            if (activity.getDeadline().before(fiveDaysFromNow) && activity.getDeadline().after(now)) {
                System.out.println("ALERT: The deadline for activity '" + activity.getName() + "' is within 5 days on " + activity.getDeadline());
            }
        }

        // Display the menu
        System.out.println("\n   Menu:");
        System.out.println("1. Add an Activity");
        System.out.println("2. Remove an Activity");
        System.out.println("3. Edit an Activity");
        System.out.println("4. View Activities");
        System.out.println("5. Exit");
        System.out.println("-----------------------------------");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                System.out.print("Enter the name of the activity: ");
                String name = scanner.nextLine();
                System.out.print("Enter the type (Assignment[1] or Project[2]): ");
                String type = scanner.nextLine();
                System.out.print("Enter the deadline (yyyy-MM-dd): ");
                String deadlineInput = scanner.nextLine();
                try {
                    Date deadline = dateFormat.parse(deadlineInput);
                    scheduler.addActivity(new Activity(name, type, deadline));
                } catch (Exception e) {
                    System.out.println("Invalid date format. Please try again.");
                }
                break;

            case 2:
                System.out.print("Enter the name of the activity to remove: ");
                String removeName = scanner.nextLine();
                scheduler.removeActivity(removeName);
                break;

            case 3:
                System.out.print("Enter the name of the activity to edit: ");
                String editName = scanner.nextLine();
                System.out.print("Enter the new name: ");
                String newName = scanner.nextLine();
                System.out.print("Enter the new type: ");
                String newType = scanner.nextLine();
                System.out.print("Enter the new deadline (yyyy-MM-dd): ");
                String newDeadlineInput = scanner.nextLine();
                try {
                    Date newDeadline = dateFormat.parse(newDeadlineInput);
                    scheduler.editActivity(editName, newName, newType, newDeadline);
                } catch (Exception e) {
                    System.out.println("Invalid date format. Please try again.");
                }
                break;

            case 4:
                scheduler.viewActivities();
                break;

            case 5:
                System.out.println("Exiting...");
                scanner.close();
                return;

            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
}