import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        EmployeeManager manager =
                new EmployeeManager();

        Scanner scanner =
                new Scanner(System.in);

        int choice;

        do {

            System.out.println(
                    "\n===== Employee Management System =====");

            System.out.println("1. Add Employee");
            System.out.println("2. Show Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Remove Employee");
            System.out.println("5. Exit");

            System.out.print(
                    "Choose option: ");

            choice =
                    Integer.parseInt(
                            scanner.nextLine());

            switch (choice) {

                case 1:

                    System.out.print(
                            "Enter ID: ");

                    int id =
                            Integer.parseInt(
                                    scanner.nextLine());

                    System.out.print(
                            "Enter Name: ");

                    String name =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Department: ");

                    String department =
                            scanner.nextLine();

                    manager.addEmployee(
                            id,
                            name,
                            department);

                    break;

                case 2:

                    manager.displayEmployees();

                    break;

                case 3:

                    System.out.print(
                            "Enter ID: ");

                    int searchId =
                            Integer.parseInt(
                                    scanner.nextLine());

                    manager.searchEmployee(
                            searchId);

                    break;

                case 4:

                    System.out.print(
                            "Enter ID: ");

                    int removeId =
                            Integer.parseInt(
                                    scanner.nextLine());

                    manager.removeEmployee(
                            removeId);

                    break;

                case 5:

                    System.out.println(
                            "Program closed.");

                    break;

                default:

                    System.out.println(
                            "Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }
}
