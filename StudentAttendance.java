import java.sql.*;
import java.util.Scanner;
public class StudentAttendance {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/college_db";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");
            System.out.print("Enter Attendance ID: ");
            int attendanceId = sc.nextInt();

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String studentName = sc.nextLine();

            System.out.print("Enter Total Classes: ");
            int totalClasses = sc.nextInt();

            System.out.print("Enter Attended Classes: ");
            int attendedClasses = sc.nextInt();
            double percentage = (attendedClasses * 100.0);
             String insertQuery = "INSERT INTO attendance VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setInt(1, attendanceId);
            ps.setInt(2, studentId);
            ps.setString(3, studentName);
            ps.setInt(4, totalClasses);
            ps.setInt(5, attendedClasses);
            ps.setDouble(6, percentage);
            ps.executeUpdate();
            System.out.println("Attendance inserted successfully!");
            ps.close();
            String selectQuery = "SELECT * FROM attendance";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("\nAll Attendance Records:");

            while (rs.next()) {
                System.out.println(
                    "Attendance ID: " + rs.getInt("attendance_id") +
                    " | Student ID: " + rs.getInt("student_id") +
                    " | Name: " + rs.getString("student_name") +
                    " | Total Classes: " + rs.getInt("total_classes") +
                    " | Attended Classes: " + rs.getInt("attended_classes") +
                    " | Percentage: " + rs.getDouble("attendance_percentage") + "%"
                );
            }

            rs.close();
            st.close();
            System.out.print("\nEnter Student ID to search: ");
            int searchId = sc.nextInt();

            String searchQuery = "SELECT * FROM attendance WHERE student_id = ?";

            PreparedStatement ps2 = con.prepareStatement(searchQuery);
            ps2.setInt(1, searchId);

            ResultSet rs2 = ps2.executeQuery();

            boolean found = false;

            while (rs2.next()) {
                found = true;

                System.out.println(
                    "Student Name: " + rs2.getString("student_name") +
                    " | Attendance Percentage: " +
                    rs2.getDouble("attendance_percentage") + "%"
                );
            }

            if (!found) {
                System.out.println("Student not found.");
            }

            rs2.close();
            ps2.close();
            System.out.print("\nEnter Student ID to update attendance: ");
            int updateId = sc.nextInt();

            String updateQuery =
                "UPDATE attendance SET total_classes = total_classes + 1, " +
                "attended_classes = attended_classes + 1 " +
                "WHERE student_id = ?";

            PreparedStatement ps3 = con.prepareStatement(updateQuery);
            ps3.setInt(1, updateId);

            int rows = ps3.executeUpdate();

            if (rows > 0) {
                System.out.println("Attendance updated successfully!");
            } else {
                System.out.println("Student not found.");
            }

            ps3.close();
            String percentageQuery =
                "UPDATE attendance SET attendance_percentage = " +
                "(attended_classes * 100.0 / total_classes) WHERE student_id = ?";

            PreparedStatement ps4 = con.prepareStatement(percentageQuery);
            ps4.setInt(1, updateId);
            ps4.executeUpdate();
            ps4.close();
             String belowQuery =
                "SELECT * FROM attendance WHERE attendance_percentage < 75";

            Statement st2 = con.createStatement();
            ResultSet rs3 = st2.executeQuery(belowQuery);

            System.out.println("\nStudents Below 75% Attendance:");

            boolean belowFound = false;

            while (rs3.next()) {
                belowFound = true;

                System.out.println(
                    "Name: " + rs3.getString("student_name") +
                    " | Percentage: " + rs3.getDouble("attendance_percentage") + "%"
                );
            }

            if (!belowFound) {
                System.out.println("No students below 75% attendance.");
            }

            rs3.close();
            st2.close();
            String aboveQuery =
                "SELECT * FROM attendance WHERE attendance_percentage > 90";

            Statement st3 = con.createStatement();
            ResultSet rs4 = st3.executeQuery(aboveQuery);

            System.out.println("\nStudents Above 90% Attendance:");

            boolean aboveFound = false;

            while (rs4.next()) {
                aboveFound = true;

                System.out.println(
                    "Name: " + rs4.getString("student_name") +
                    " | Percentage: " + rs4.getDouble("attendance_percentage") + "%"
                );
            }

            if (!aboveFound) {
                System.out.println("No students above 90% attendance.");
            }

            rs4.close();
            st3.close();

            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }



        }
    }

