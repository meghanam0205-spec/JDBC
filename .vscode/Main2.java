
import java.sql.*;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/ecommerce_db";
        String username = "root";
        String password = "admin@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            System.out.print("\nEnter Minimum Price: ");
            double minPrice = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double maxPrice = sc.nextDouble();

            if (minPrice > maxPrice) {
                System.out.println("Invalid Price Range!");
            } else {

                String query =
                    "SELECT product_name, price FROM products " +
                    "WHERE price BETWEEN ? AND ?";

                PreparedStatement ps = con.prepareStatement(query);

                ps.setDouble(1, minPrice);
                ps.setDouble(2, maxPrice);

                ResultSet rs = ps.executeQuery();

                System.out.println("\nProducts Within Price Range:");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                        rs.getString("product_name") +
                        " : Rs. " +
                        rs.getDouble("price")
                    );
                }

                if (!found) {
                    System.out.println(
                        "No Products Available in This Price Range!"
                    );
                }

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