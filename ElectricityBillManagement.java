import java.sql.*;
import java.util.Scanner;

public class ElectricityBillManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/electicityboard";
        String username = "root";
        String password = "sneha955";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully.");

            // 1. Insert electricity bill details
            String sql = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.println("Enter Bill ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Customer Name:");
            String name = sc.nextLine();

            System.out.println("Enter Units Consumed:");
            int units = sc.nextInt();

            System.out.println("Enter Amount:");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter Payment Status:");
            String status = sc.nextLine();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, units);
            ps.setDouble(4, amount);
            ps.setString(5, status);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bill inserted successfully!");
            }

            // 2. Display all electricity bills
            System.out.println("\n--- All Electricity Bills ---");
            displayBills(con);

            // 3. Search bill using Bill ID
            System.out.println("\nEnter Bill ID to search:");
            int searchId = sc.nextInt();

            String search = "SELECT * FROM electricity_bills WHERE bill_id=?";
            PreparedStatement ps2 = con.prepareStatement(search);
            ps2.setInt(1, searchId);

            ResultSet rs = ps2.executeQuery();

            if (rs.next()) {
                System.out.println("Bill ID: " + rs.getInt("bill_id"));
                System.out.println("Customer Name: " + rs.getString("customer_name"));
                System.out.println("Units Consumed: " + rs.getInt("units_consumed"));
                System.out.println("Amount: " + rs.getDouble("amount"));
                System.out.println("Payment Status: " + rs.getString("payment_status"));
            } else {
                System.out.println("Bill ID not found!");
            }

            // 4. Display unpaid bills
            System.out.println("\n--- Unpaid Bills ---");

            Statement st = con.createStatement();
            ResultSet rs2 = st.executeQuery(
                "SELECT * FROM electricity_bills WHERE payment_status='Unpaid'"
            );

            while (rs2.next()) {
                System.out.println(
                    rs2.getInt("bill_id") + "\t" +
                    rs2.getString("customer_name") + "\t" +
                    rs2.getDouble("amount")
                );
            }

            // 5. Display customers who consumed more than 200 units
            System.out.println("\n--- Customers Consuming More Than 200 Units ---");

            ResultSet rs3 = st.executeQuery(
                "SELECT * FROM electricity_bills WHERE units_consumed > 200"
            );

            while (rs3.next()) {
                System.out.println(
                    rs3.getString("customer_name") + "\t" +
                    rs3.getInt("units_consumed")
                );
            }

            // 6. Update payment status after payment
            System.out.println("\nEnter Bill ID to update payment status:");
            int updateId = sc.nextInt();

            String update = "UPDATE electricity_bills SET payment_status='Paid' WHERE bill_id=?";
            PreparedStatement ps3 = con.prepareStatement(update);

            ps3.setInt(1, updateId);

            int updatedRows = ps3.executeUpdate();

            if (updatedRows > 0) {
                System.out.println("Payment status updated successfully!");
            } else {
                System.out.println("Bill ID not found!");
            }

            // 7. Display total amount of unpaid bills
            ResultSet rs4 = st.executeQuery(
                "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status='Unpaid'"
            );

            if (rs4.next()) {
                System.out.println("\nTotal Unpaid Amount: " + rs4.getDouble("total"));
            }

            rs.close();
            rs2.close();
            rs3.close();
            rs4.close();
            ps.close();
            ps2.close();
            ps3.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }

    // Method to display all bills
    static void displayBills(Connection con) throws SQLException {

        String sql = "SELECT * FROM electricity_bills";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("Bill ID\tCustomer Name\tUnits\tAmount\tStatus");

        while (rs.next()) {
            System.out.println(
                rs.getInt("bill_id") + "\t" +
                rs.getString("customer_name") + "\t" +
                rs.getInt("units_consumed") + "\t" +
                rs.getDouble("amount") + "\t" +
                rs.getString("payment_status")
            );
        }

        rs.close();
        st.close();
    }
}