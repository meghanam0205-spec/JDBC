
import java.sql.*;
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/attendance_db";
        String username = "root";
        String password = "admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // 1. Insert attendance details
            System.out.print("\nEnter Attendance ID: ");
            int attendanceId = sc.nextInt();

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Total Classes: ");
            int total = sc.nextInt();

            System.out.print("Enter Attended Classes: ");
            int attended = sc.nextInt();

            if (total <= 0 || attended < 0 || attended > total) {
                System.out.println("Invalid Attendance Details!");
                con.close();
                sc.close();
                return;
            }

            double percentage = (attended * 100.0) / total;

            String insertQuery =
                "INSERT INTO attendance VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);

            ps.setInt(1, attendanceId);
            ps.setInt(2, studentId);
            ps.setString(3, name);
            ps.setInt(4, total);
            ps.setInt(5, attended);
            ps.setDouble(6, percentage);

            ps.executeUpdate();

            System.out.println("Attendance Inserted Successfully!");

            // 2. Display all attendance records
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM attendance"
            );

            System.out.println("\nAll Attendance Records:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("attendance_id") + " " +
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getInt("total_classes") + " " +
                    rs.getInt("attended_classes") + " " +
                    rs.getDouble("attendance_percentage") + "%"
                );
            }

            rs.close();

            // 3. Search attendance using student ID
            System.out.print("\nEnter Student ID to Search: ");
            int searchId = sc.nextInt();

            PreparedStatement search = con.prepareStatement(
                "SELECT * FROM attendance WHERE student_id = ?"
            );

            search.setInt(1, searchId);

            rs = search.executeQuery();

            if (rs.next()) {
                System.out.println("\nStudent Attendance Details:");
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Total Classes: " + rs.getInt("total_classes"));
                System.out.println("Attended Classes: " + rs.getInt("attended_classes"));
                System.out.println("Attendance: " +
                    rs.getDouble("attendance_percentage") + "%");
            } else {
                System.out.println("Student Record Not Found!");
            }

            rs.close();
            search.close();

            // 4. Update attendance after a new class
            System.out.print("\nEnter Student ID to Update Attendance: ");
            int updateId = sc.nextInt();

            String updateQuery =
                "UPDATE attendance " +
                "SET total_classes = total_classes + 1, " +
                "attended_classes = attended_classes + 1, " +
                "attendance_percentage = " +
                "((attended_classes + 1) * 100.0) / (total_classes + 1) " +
                "WHERE student_id = ?";

            PreparedStatement update = con.prepareStatement(updateQuery);

            update.setInt(1, updateId);

            int rows = update.executeUpdate();

            if (rows > 0) {
                System.out.println("Attendance Updated Successfully!");
            } else {
                System.out.println("Student ID Not Found!");
            }

            update.close();

            // 5. Display students below 75%
            rs = st.executeQuery(
                "SELECT * FROM attendance " +
                "WHERE attendance_percentage < 75"
            );

            System.out.println("\nStudents Below 75% Attendance:");

            while (rs.next()) {
                System.out.println(
                    rs.getString("student_name") + " : " +
                    rs.getDouble("attendance_percentage") + "%"
                );
            }

            rs.close();

            // 6. Display students above 90%
            rs = st.executeQuery(
                "SELECT * FROM attendance " +
                "WHERE attendance_percentage > 90"
            );

            System.out.println("\nStudents Above 90% Attendance:");

            while (rs.next()) {
                System.out.println(
                    rs.getString("student_name") + " : " +
                    rs.getDouble("attendance_percentage") + "%"
                );
            }

            rs.close();
            st.close();
            ps.close();
            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}