
import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "admin@123";
        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );
            System.out.println("Database Connected Successfully!");
            String selectQuery = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);
            System.out.println("\nAll Student Records:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getString("department") + " " +
                    rs.getInt("age")
                );
            }
            rs.close();
            st.close();
            System.out.print("\nEnter Student ID to Delete: ");
            int id = sc.nextInt();
            String deleteQuery =
                "DELETE FROM students WHERE student_id = ?";
            PreparedStatement ps = con.prepareStatement(deleteQuery);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Record Deleted Successfully!");
            } else {
                System.out.println("No Record Deleted. Student ID Not Found!");
            }
            ps.close();
            System.out.println("\nRemaining Student Records:");
            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery(selectQuery);
            while (rs2.next()) {
                System.out.println(
                    rs2.getInt("student_id") + " " +
                    rs2.getString("student_name") + " " +
                    rs2.getString("department") + " " +
                    rs2.getInt("age")
                );
            }
            rs2.close();
            st2.close();
            con.close();
            sc.close();
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
