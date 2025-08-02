package com.demo.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcExample {
	public static void main(String args[]) throws ClassNotFoundException, SQLException {
		String url="jdbc:mysql://localhost:3306/jdbc2";
		String userName="root";
		String pwd="root";
		String query="select * from icecream";
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,userName,pwd);
		Statement st=con.createStatement();
//		st.executeQuery(query);
		ResultSet rs=st.executeQuery(query);
		while (rs.next()) {
//			int id=rs.getInt(1);
			String name=rs.getString(2);
			String brand=rs.getString(3);
			
		
			System.out.println( "Name is: "+name+" brand is :"+brand);
		}
		st.close();
		con.close();
	}
}



