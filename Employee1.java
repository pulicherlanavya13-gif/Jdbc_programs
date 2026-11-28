
import java.sql.*;
import java.util.Scanner;

public class Employee1{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_db";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");

            // Display employees from selected department
            System.out.print("Enter department name: ");
            String dept = sc.nextLine();

            String query = "SELECT emp_id, emp_name, department, salary FROM employees WHERE department = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, dept);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    "ID: " + rs.getInt("emp_id") +
                    " | Name: " + rs.getString("emp_name") +
                    " | Department: " + rs.getString("department") +
                    " | Salary: " + rs.getDouble("salary")
                );
            }

            if (!found) {
                System.out.println("No employees found.");
            }

            rs.close();
            ps.close();

            // Count employees in each department
            String countQuery = "SELECT department, COUNT(*) AS total FROM employees GROUP BY department";

            PreparedStatement ps2 = con.prepareStatement(countQuery);
            ResultSet rs2 = ps2.executeQuery();

            System.out.println("\nEmployee Count in Each Department:");

            while (rs2.next()) {
                System.out.println(
                    "Department: " + rs2.getString(1) +
                    " | Total Employees: " + rs2.getInt(2)
                );
            }

            rs2.close();
            ps2.close();

            // Average salary
            String avgQuery = "SELECT AVG(salary) FROM employees";

            PreparedStatement ps3 = con.prepareStatement(avgQuery);
            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println("\nAverage Salary: " + rs3.getDouble(1));
            }

            rs3.close();
            ps3.close();

            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
