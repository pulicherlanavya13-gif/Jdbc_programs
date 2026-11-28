import java.sql.*;
import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/college_stud";
         String username="root";
        String password="Admin@123";  
        try{
            Connection con = DriverManager.getConnection(url,username,password);
             System.out.println("Database Connected");

             System.out.println("Enter Student ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Student Name:");
            String name = sc.nextLine();

            System.out.println("Enter Age:");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Department:");
            String department = sc.nextLine();

            System.out.println("Enter Email:");
            String email = sc.nextLine();
            String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
        
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setString(5, email);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student registered successfully!");
            }
            String selectQuery = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);
            System.out.println("\nRegistered Students:");
            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Student Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));
            }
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