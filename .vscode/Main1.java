
import java.sql.*;
import java.util.Scanner;
public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/electricity_db";
        String username = "root";
        String password = "admin@123";
        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );
            System.out.println("Database Connected Successfully!");
            System.out.print("\nEnter Bill ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Units Consumed: ");
            int units = sc.nextInt();
            System.out.print("Enter Bill Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Payment Status (Paid/Unpaid): ");
            String status = sc.nextLine();
            String insertQuery =
                "INSERT INTO electricity_bills VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, units);
            ps.setDouble(4, amount);
            ps.setString(5, status);
            ps.executeUpdate();
            System.out.println("Bill Details Inserted Successfully!");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT * FROM electricity_bills"
            );
            System.out.println("\nAll Electricity Bills:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getInt("units_consumed") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getString("payment_status")
                );
            }
            rs.close();
            System.out.print("\nEnter Bill ID to Search: ");
            int searchId = sc.nextInt();
            PreparedStatement search = con.prepareStatement(
                "SELECT * FROM electricity_bills WHERE bill_id = ?"
            );
            search.setInt(1, searchId);
            ResultSet searchRs = search.executeQuery();
            if (searchRs.next()) {
                System.out.println("\nBill Found:");
                System.out.println("Bill ID: " + searchRs.getInt("bill_id"));
                System.out.println("Customer: " + searchRs.getString("customer_name"));
                System.out.println("Units: " + searchRs.getInt("units_consumed"));
                System.out.println("Amount: " + searchRs.getDouble("amount"));
                System.out.println("Status: " + searchRs.getString("payment_status"));
            } else {
                System.out.println("Bill Not Found!");
            }
            searchRs.close();
            search.close();
            rs = st.executeQuery(
                "SELECT * FROM electricity_bills WHERE payment_status = 'Unpaid'"
            );
            System.out.println("\nUnpaid Electricity Bills:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getDouble("amount")
                );
            }
            rs.close();
            rs = st.executeQuery(
                "SELECT * FROM electricity_bills WHERE units_consumed > 200"
            );
            System.out.println("\nCustomers Consuming More Than 200 Units:");
            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + " - " +
                    rs.getInt("units_consumed") + " Units"
                );
            }
            rs.close();
            System.out.print("\nEnter Bill ID to Update Payment: ");
            int updateId = sc.nextInt();
            PreparedStatement update = con.prepareStatement(
                "UPDATE electricity_bills SET payment_status = 'Paid' WHERE bill_id = ?"
            );
            update.setInt(1, updateId);
            int rows = update.executeUpdate();
            if (rows > 0) {
                System.out.println("Payment Status Updated Successfully!");
            } else {
                System.out.println("Bill ID Not Found!");
            }
            update.close();
            rs = st.executeQuery(
                "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status = 'Unpaid'"
            );
            if (rs.next()) {
                System.out.println(
                    "\nTotal Amount of Unpaid Bills: " +
                    rs.getDouble("total")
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
