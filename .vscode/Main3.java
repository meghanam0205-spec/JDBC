
import java.sql.*;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "admin@123";

        try {
            
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            System.out.print("\nEnter Department Name: ");
            String dept = sc.nextLine();

            String query =
                "SELECT * FROM employees WHERE department = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, dept);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nEmployees in " + dept + " Department:");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary")
                );
            }

            if (!found) {
                System.out.println("No Employees Found!");
            }

            rs.close();
            ps.close();

            String countQuery =
                "SELECT department, COUNT(*) AS total " +
                "FROM employees GROUP BY department";

            Statement st = con.createStatement();
            rs = st.executeQuery(countQuery);

            System.out.println("\nDepartment-wise Employee Count:");

            while (rs.next()) {
                System.out.println(
                    rs.getString("department") + " : " +
                    rs.getInt("total")
                );
            }

            rs.close();

            String avgQuery =
                "SELECT AVG(salary) AS average_salary FROM employees";

            rs = st.executeQuery(avgQuery);

            if (rs.next()) {
                System.out.println(
                    "\nAverage Salary: " +
                    rs.getDouble("average_salary")
                );
            }

            rs.close();
            st.close();
            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
