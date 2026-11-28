import java.sql.*;
import java.util.Scanner;
public class Employee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "Admin@123";

        try {

            // 1. Establish JDBC Connection
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully!");

            // 2. Accept Employee Details
            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine();

            System.out.println("Enter Designation:");
            String designation = sc.nextLine();

            System.out.println("Enter Salary:");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.println("Enter Department:");
            String department = sc.nextLine();

            // 3. Insert Employee Details
            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setDouble(4, salary);
            ps.setString(5, department);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee registered successfully!");
            }

            // 4. Retrieve All Employee Records
            String selectQuery = "SELECT * FROM employees";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\n--- Employee Details ---");

            while (rs.next()) {

                System.out.println("Employee ID: " + rs.getInt("employee_id"));

                System.out.println("Employee Name: " + rs.getString("employee_name"));

                System.out.println("Designation: " + rs.getString("designation"));

                System.out.println("Salary: " + rs.getDouble("salary"));

                System.out.println("Department: " + rs.getString("department"));

                System.out.println("--------------------------");
            }

            // 5. Close Resources
            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println(e);

        }

        sc.close();
    }
}