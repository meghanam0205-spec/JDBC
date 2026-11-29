
import java.util.Scanner;

public class Main9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        int choice;

        do {

            System.out.println(
                "\n========== EMPLOYEE MANAGEMENT SYSTEM =========="
            );

            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            System.out.print("\nEnter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        service.addEmployee();
                        break;

                    case 2:
                        service.viewEmployees();
                        break;

                    case 3:
                        service.searchEmployee();
                        break;

                    case 4:
                        service.updateEmployee();
                        break;

                    case 5:
                        service.updateSalary();
                        break;

                    case 6:
                        service.deleteEmployee();
                        break;

                    case 7:
                        service.displayByDepartment();
                        break;

                    case 8:
                        service.highestPaidEmployee();
                        break;

                    case 9:
                        service.averageSalary();
                        break;

                    case 10:
                        System.out.println(
                            "Thank you for using Employee Management System!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice! Please enter 1 to 10."
                        );
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 10);

        sc.close();
    }
}
