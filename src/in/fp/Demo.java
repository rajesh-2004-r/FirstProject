package in.fp;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class Demo {
	void m() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("loaded and registered");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306 ? user=root & password=tiger" );
			System.out.println(con);
			System.out.println("connection Established");
			
			Statement stmt= con.createStatement();
			System.out.println("created a platform");
			System.out.println(stmt);
			
			
//			String qry="insert into dummy.student values(2,'nithish',21)";
//			boolean b=stmt.execute(qry);
//			System.out.println(b);
		
		String qry1="select * from dummy.student";
		boolean b1=stmt.execute(qry1);
		System.out.println(b1);
		
		} catch (ClassNotFoundException | SQLException e){
			
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Demo d=new Demo();
		d.m();
	}
}

