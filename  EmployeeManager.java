import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees;

    public EmployeeManager() {
        employees = new ArrayList<>();
    }

    public void addEmployee(
            int id,
            String name,
            String department) {

        employees.add(
            new Employee(id, name, department)
        );

        System.out.println("Employee added.");
    }

    public void displayEmployees() {

        if (employees.isEmpty()) {

            System.out.println(
                "No employees available."
            );

            return;
        }

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    public void searchEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {

                System.out.println(
                    "Employee found:"
                );

                System.out.println(employee);

                return;
            }
        }

        System.out.println(
            "Employee not found."
        );
    }

    public void removeEmployee(int id) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {

                employees.remove(employee);

                System.out.println(
                    "Employee removed."
                );

                return;
            }
        }

        System.out.println(
            "Employee not found."
        );
    }
}
