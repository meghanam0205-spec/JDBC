
import java.sql.*;
import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/sales_db";
        String username = "root";
        String password = "admin@123";

        try {
            // Establish connection
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Connected to Sales Database");

            // 1. Display all sales
            System.out.println("\n--- ALL SALES RECORDS ---");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM sales"
            );

            while (rs.next()) {
                System.out.println(
                    rs.getInt("sale_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("product_name") + " " +
                    rs.getInt("quantity") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getDate("sale_date")
                );
            }

            rs.close();

            // 2. Calculate total revenue
            String query =
                "SELECT SUM(amount) AS total_revenue FROM sales";

            rs = st.executeQuery(query);
            rs.next();

            System.out.println(
                "\nTotal Revenue: " +
                rs.getDouble("total_revenue")
            );

            rs.close();

            // 3. Calculate average sales amount
            rs = st.executeQuery(
                "SELECT AVG(amount) AS average_sales FROM sales"
            );

            rs.next();

            System.out.println(
                "Average Sales Amount: " +
                rs.getDouble("average_sales")
            );

            rs.close();

            // 4. Find highest sales amount
            rs = st.executeQuery(
                "SELECT MAX(amount) AS highest_sales FROM sales"
            );

            rs.next();

            System.out.println(
                "Highest Sales Amount: " +
                rs.getDouble("highest_sales")
            );

            rs.close();

            // 5. Find lowest sales amount
            rs = st.executeQuery(
                "SELECT MIN(amount) AS lowest_sales FROM sales"
            );

            rs.next();

            System.out.println(
                "Lowest Sales Amount: " +
                rs.getDouble("lowest_sales")
            );

            rs.close();

            // 6. Count total transactions
            rs = st.executeQuery(
                "SELECT COUNT(*) AS total_transactions FROM sales"
            );

            rs.next();

            System.out.println(
                "Total Transactions: " +
                rs.getInt("total_transactions")
            );

            rs.close();

            // 7. Display sales for a particular date
            System.out.print(
                "\nEnter date (YYYY-MM-DD): "
            );

            String date = sc.nextLine();

            String sql =
                "SELECT * FROM sales WHERE sale_date = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(date));

            rs = ps.executeQuery();

            System.out.println("\n--- SALES ON " + date + " ---");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("sale_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("product_name") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getDate("sale_date")
                );
            }

            if (!found) {
                System.out.println("No sales found on this date.");
            }

            // Close resources
            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
