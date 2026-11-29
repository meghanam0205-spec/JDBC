
import java.sql.*;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/login_db";
        String username = "root";
        String password = "admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                // User Registration
                System.out.print("\nEnter Username: ");
                String name = sc.nextLine();

                System.out.print("Enter Password: ");
                String pass = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                String insertQuery =
                    "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";

                PreparedStatement ps = con.prepareStatement(insertQuery);

                ps.setString(1, name);
                ps.setString(2, pass);
                ps.setString(3, email);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Registration Successful!");
                }

                ps.close();

            } else if (choice == 2) {

                // User Login
                System.out.print("\nEnter Username: ");
                String name = sc.nextLine();

                System.out.print("Enter Password: ");
                String pass = sc.nextLine();

                String loginQuery =
                    "SELECT * FROM users WHERE username = ? AND password = ?";

                PreparedStatement ps = con.prepareStatement(loginQuery);

                ps.setString(1, name);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("Login Successful! Welcome " + name);
                } else {
                    System.out.println("Invalid Username or Password!");
                }

                rs.close();
                ps.close();

            } else {
                System.out.println("Invalid Choice!");
            }

            con.close();
            sc.close();

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Username Already Exists!");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
