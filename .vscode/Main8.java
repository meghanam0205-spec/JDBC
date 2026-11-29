
import java.sql.*;

public class Main8 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/shopping_db";
        String username = "root";
        String password = "admin@123";

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Connected to Shopping Database");

            Statement st = con.createStatement();
            ResultSet rs;

            // 1. Customer names with purchased products
            System.out.println("\n--- CUSTOMER PURCHASE DETAILS ---");

            String query1 =
                "SELECT c.customer_name, p.product_name " +
                "FROM customers c " +
                "INNER JOIN orders o ON c.customer_id = o.customer_id " +
                "INNER JOIN products p ON o.product_id = p.product_id";

            rs = st.executeQuery(query1);

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + " - " +
                    rs.getString("product_name")
                );
            }

            rs.close();

            // 2. Product names, quantities and total amounts
            System.out.println("\n--- PRODUCT ORDER DETAILS ---");

            String query2 =
                "SELECT p.product_name, o.quantity, o.total_amount " +
                "FROM products p " +
                "INNER JOIN orders o ON p.product_id = o.product_id";

            rs = st.executeQuery(query2);

            while (rs.next()) {
                System.out.println(
                    rs.getString("product_name") +
                    " | Quantity: " + rs.getInt("quantity") +
                    " | Amount: " + rs.getDouble("total_amount")
                );
            }

            rs.close();

            // 3. Display all customers including those without orders
            System.out.println("\n--- ALL CUSTOMERS ---");

            String query3 =
                "SELECT c.customer_id, c.customer_name, " +
                "p.product_name " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "LEFT JOIN products p ON o.product_id = p.product_id " +
                "ORDER BY c.customer_id, o.order_id";

            rs = st.executeQuery(query3);

            while (rs.next()) {

                String product = rs.getString("product_name");

                if (product == null) {
                    product = "No Orders";
                }

                System.out.println(
                    rs.getInt("customer_id") + " " +
                    rs.getString("customer_name") + " - " +
                    product
                );
            }

            rs.close();

            // 4. Total number of orders for each customer
            System.out.println("\n--- CUSTOMER ORDER COUNT ---");

            String query4 =
                "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name " +
                "ORDER BY c.customer_id";

            rs = st.executeQuery(query4);

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") +
                    " - Total Orders: " +
                    rs.getInt("total_orders")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
