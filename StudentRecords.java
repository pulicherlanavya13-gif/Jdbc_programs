import java.sql.*;
import java.util.Scanner;

import com.mysql.cj.protocol.Resultset;
public class StudentRecords {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String url="jdbc:mysql://localhost:3306/StudentRecords";
        String username="root";
        String password="Admin@123";
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Data base connected");
        System.out.println("enter student id");
        int student_id=sc.nextInt();
        String deleteQuery="Delete from students where student_id=?";
        PreparedStatement ps=con.prepareStatement(deleteQuery);
        ps.setInt(1,student_id);
        int row=ps.executeUpdate();
        if(row>0){
            System.out.println("deleted successfuly");
        }
        else{
            System.out.println("Not deleted");
        }
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("Select * from students");
        while(rs.next())
        {
          System.out.println(
        rs.getInt("student_id") + " " +
        rs.getString("name") + " " +
        rs.getInt("age") + " " +
        rs.getString("department") + " " +
        rs.getInt("marks")
        );
        }
        rs.close();
        st.close();
        sc.close();
        con.close();
        ps.close();
    }catch(Exception e){
        System.out.println(e.getMessage());
    }

        
    }
}
