package jdbcops;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCOPS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/student_db";
		String username="root";
		String password="TejaSwi@1234";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,username,password);
			System.out.println("Mysql connected to jdbc program");
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("SELECT *FROM student");
			while(rs.next()) {
				int sno=rs.getInt("sno");
				String name=rs.getString("name");
				System.out.println(sno+""+name);
			}
			con.close();
			
		}catch(Exception e) {
			
		}
	}

}
