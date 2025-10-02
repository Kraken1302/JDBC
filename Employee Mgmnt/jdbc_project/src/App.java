import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Employee Management System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee Name");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        int salary = sc.nextInt();

                        Employee e = new Employee(id, name, email, salary);
                        EmployeeDao.createEmployee(e);
                        System.out.println("Employee Added Successfully!");
                        break;

                    case 2:
                        ArrayList<Employee> list = EmployeeDao.readAllEmployee();
                        for (Employee emp : list) {
                            System.out.println(emp);
                        }
                        break;

                    case 3:
                        System.out.print("Enter Employee ID to update: ");
                        int uid = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new Name: ");
                        String newName = sc.nextLine();
                        EmployeeDao.updateEmployee(uid, newName);
                        System.out.println("Employee Updated Successfully!");
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to delete: ");
                        int did = sc.nextInt();
                        EmployeeDao.deleteEmployee(did);
                        System.out.println("Employee Deleted Successfully!");
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
