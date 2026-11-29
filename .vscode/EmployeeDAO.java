
import java.sql.*;
import java.util.Scanner;

public class EmployeeDAO {

    private Scanner sc;

    // Constructor
    public EmployeeDAO(Scanner sc) {
        this.sc = sc;
    }

    // 1. Add Employee
    public void addEmployee() {

        String sql = "INSERT INTO employee VALUES (?, ?, ?, ?, ?)";

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (id <= 0 || salary < 0 ||
                name.trim().isEmpty()) {
                System.out.println("Invalid employee details.");
                return;
            }

            EmployeeDAO emp = new Employee(
                id, name, email, dept, salary
            );

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, emp.getEmployeeId());
                ps.setString(2, emp.getEmployeeName());
                ps.setString(3, emp.getEmail());
                ps.setString(4, emp.getDepartment());
                ps.setDouble(5, emp.getSalary());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Employee added successfully!");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers.");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 2. View All Employees
    public void viewEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            System.out.println("\n--- EMPLOYEE DETAILS ---");

            while (rs.next()) {
                found = true;
                displayEmployee(rs);
            }

            if (!found) {
                System.out.println("No employee records found.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Search Employee
    public void searchEmployee() {

        String sql = "SELECT * FROM employee WHERE employee_id = ?";

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        displayEmployee(rs);
                    } else {
                        System.out.println("Employee not found!");
                    }
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid employee ID.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Update Employee Details
    public void updateEmployee() {

        String sql = "UPDATE employee SET employee_name=?, " +
                     "email=?, department=? WHERE employee_id=?";

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Email: ");
            String email = sc.nextLine();

            System.out.print("Enter New Department: ");
            String dept = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, dept);
                ps.setInt(4, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Employee details updated!");
                } else {
                    System.out.println("Employee not found!");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid employee ID.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 5. Update Employee Salary
    public void updateSalary() {

        String sql = "UPDATE employee SET salary=? WHERE employee_id=?";

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (salary < 0) {
                System.out.println("Salary cannot be negative.");
                return;
            }

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setDouble(1, salary);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Salary updated successfully!");
                } else {
                    System.out.println("Employee not found!");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 6. Delete Employee
    public void deleteEmployee() {

        String sql = "DELETE FROM employee WHERE employee_id=?";

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Employee deleted successfully!");
                } else {
                    System.out.println("Employee not found!");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid employee ID.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 7. Display Employees by Department
    public void displayByDepartment() {

        String sql = "SELECT * FROM employee WHERE department=?";

        try {
            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, dept);

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {
                        found = true;
                        displayEmployee(rs);
                    }

                    if (!found) {
                        System.out.println(
                            "No employees in this department."
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 8. Display Highest Paid Employee
    public void highestPaidEmployee() {

        String sql = "SELECT * FROM employee WHERE salary = " +
                     "(SELECT MAX(salary) FROM employee)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- HIGHEST PAID EMPLOYEE ---");

            if (rs.next()) {
                displayEmployee(rs);
            } else {
                System.out.println("No employee records found.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 9. Display Average Salary
    public void averageSalary() {

        String sql = "SELECT AVG(salary) AS average_salary FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println(
                    "Average Salary: " +
                    rs.getDouble("average_salary")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Common method
    private void displayEmployee(ResultSet rs)
            throws SQLException {

        System.out.println(
            "ID: " + rs.getInt("employee_id") +
            " | Name: " + rs.getString("employee_name") +
            " | Email: " + rs.getString("email") +
            " | Department: " + rs.getString("department") +
            " | Salary: " + rs.getDouble("salary")
        );
    }
}
