import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException {
        EmployeeDao dao = EmployeeDaoFactory.getEmployeeDao();
        Scanner scanner = new Scanner(System.in);
        boolean flag = true;
        while (flag) {
            System.out.println("**********************************");
            System.out.println("Select from the following options:");
            System.out.println("**********************************");
            System.out.println("PRESS 1: Add Employee");
            System.out.println("PRESS 2: Update Employee");
            System.out.println("PRESS 3: Delete Employee");
            System.out.println("PRESS 4: Get All Employees");
            System.out.println("PRESS 5: Get Employee By ID");
            System.out.println("PRESS 6: Exit");
            System.out.println("*********************************");
            int input = scanner.nextInt();
            scanner.nextLine();
            switch (input) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    Employee newEmp = new Employee(0, name, email);
                    dao.addEmployee(newEmp);
                    break;
                case 2:
                    System.out.print("Enter Employee ID to update: ");
                    int uid = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine();
                    Employee updatedEmp = new Employee(uid, newName, newEmail);
                    dao.updateEmployee(updatedEmp);
                    break;
                case 3:
                    System.out.print("Enter Employee ID to delete: ");
                    int did = scanner.nextInt();
                    dao.deleteEmployee(did);
                    break;
                case 4:
                    List<Employee> employees = dao.getAllEmployees();
                    if (employees.isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        for (Employee e : employees) {
                            System.out.println(
                                    e.getId() + "  " +
                                            e.getName() + "  " +
                                            e.getEmail()
                            );
                        }
                    }
                    break;
                case 5:
                    System.out.print("Enter Employee ID: ");
                    int gid = scanner.nextInt();
                    Employee emp = dao.getEmployeeById(gid);
                    if (emp != null) {
                        System.out.println(
                                emp.getId() + "  " +
                                        emp.getName() + "  " +
                                        emp.getEmail()
                        );
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 6:
                    flag = false;
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again choosing the input between 1-6.");
            }
        }
        scanner.close();
    }
}
