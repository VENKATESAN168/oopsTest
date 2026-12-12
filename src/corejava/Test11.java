package corejava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class Test11 {
	   public static void main(String[] args) throws SQLException {
	        String url = "jdbc:mysql://localhost:3306/college_db";
	        String username = "root";
	        String password = "sql@123";
	        Connection con = DriverManager.getConnection(url, username, password);
	        String query = "Select * from student";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	                System.out.println("ID: " + rs.getInt("id"));
	                System.out.println("Name: " + rs.getString("name"));
	                System.out.println("Age: " + rs.getInt("age"));
	               // System.out.println("Course: " + rs.getString("course");
	            }

	            con.close();
	   }
}
