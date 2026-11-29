
import java.sql.*;
import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/customer_db";
        String username = "root";
        String password = "admin@123";

        try {
            // Establish database connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            // Accept customer ID
            System.out.print("\nEnter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            // Search customer details
            String searchQuery =
                "SELECT * FROM customers WHERE customer_id = ?";

            PreparedStatement ps = con.prepareStatement(searchQuery);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nExisting Customer Details:");
                System.out.println("Customer ID: " + rs.getInt("customer_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Phone: " + rs.getString("phone"));

                rs.close();
                ps.close();

                // Accept new contact details
                System.out.print("\nEnter New Email: ");
                String newEmail = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String newPhone = sc.nextLine();

                // Update customer details
                String updateQuery =
                    "UPDATE customers SET email = ?, phone = ? WHERE customer_id = ?";

                PreparedStatement update = con.prepareStatement(updateQuery);

                update.setString(1, newEmail);
                update.setString(2, newPhone);
                update.setInt(3, id);

                int rows = update.executeUpdate();

                if (rows > 0) {
                    System.out.println("\nCustomer Details Updated Successfully!");
                }

                update.close();

                // Retrieve updated customer details
                PreparedStatement display = con.prepareStatement(searchQuery);
                display.setInt(1, id);

                ResultSet updatedRs = display.executeQuery();

                if (updatedRs.next()) {
                    System.out.println("\nUpdated Customer Details:");
                    System.out.println("Customer ID: " + updatedRs.getInt("customer_id"));
                    System.out.println("Customer Name: " + updatedRs.getString("customer_name"));
                    System.out.println("Email: " + updatedRs.getString("email"));
                    System.out.println("Phone: " + updatedRs.getString("phone"));
                }

                updatedRs.close();
                display.close();
            } else {
                System.out.println("Customer ID Not Found!");
                rs.close();
                ps.close();
            }
            con.close();
            sc.close();
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
