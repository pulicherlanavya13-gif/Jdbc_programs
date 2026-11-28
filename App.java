import java.sql.*;
import java.util.Scanner;
class App{
    public static void main(String[] args){
    //url
    String url="jdbc:mysql://localhost:3306/stud_db";
    //Username
    String username="root";
    //password
    String password="Admin@123";
    try{
    //establish connection
    Connection con=DriverManager.getConnection(url,username,password);
    System.out.println("Database connected");

    String query="INSERT INTO students values(?,?,?,?)";
    PreparedStatement ps=con.prepareStatement(query);
    Scanner sc=new Scanner(System.in);
    int id=sc.nextInt();
    String name=sc.nextLine();
    String department=sc.nextLine();
    int age=sc.nextInt();
    ps.setInt(1,id);
    ps.setString(2,name);
    ps.setString(3,department);
    ps.setInt(4,age);
    ps.executeUpdate();
    }catch(Exception e){
        System.out.println("Error !!!!!!!");
    }

    }
}
