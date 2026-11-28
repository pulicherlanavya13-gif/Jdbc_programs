
import java.sql.*;
import java.util.Scanner;

public class Products1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/ecommerce_db";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            System.out.print("Enter Minimum Price: ");
            double Minprice = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double Maxprice = sc.nextDouble();

            String query = "SELECT * FROM products WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, Minprice);
            ps.setDouble(2, Maxprice);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    "Product Name: " + rs.getString("product_name") +
                    " | Price: ₹" + rs.getDouble("price")
                );
            }

            if (!found) {
                System.out.println("No products available in this price range.");
            }

            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
