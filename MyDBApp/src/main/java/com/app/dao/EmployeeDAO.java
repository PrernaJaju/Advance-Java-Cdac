package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.app.model.Employee;

public class EmployeeDAO {
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Connection Establish");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emp", "root",
				"pjs123");
		System.out.println("Connection done!");
		return con;
	}
	
	public static int employeeRegistration (Employee e) {
		int i=0;
		try {
			System.out.println("e:"+e);
			
			Connection con = getConnection();
			PreparedStatement pstmt = con.prepareStatement("insert into employee(firstName, password , email,gender ,age )"
					+ "values(?,?,?,?,?)");
			
		pstmt.setString(1,e.getName());
		pstmt.setString(2,e.getPassword());
		pstmt.setString(1,e.getEmail());
		pstmt.setString(1,e.getGender());
		pstmt.setString(1,e.getAge());

		 i=pstmt.executeUpdate();
		return i;
			
		}catch(Exception e1){
			return 0;
		}
		
	}
	
	public static boolean validateEmployee(Employee e) throws ClassNotFoundException, SQLException {
		Connection con = getConnection();
		PreparedStatement pstmt = con.prepareStatement("select * "
				+ "from employee where email=? and password=?");
		
				
				pstmt.setString(1, e.getEmail());
				pstmt.setString(2, e.getPassword());
				
				ResultSet rs = pstmt.executeQuery();
				boolean ans = rs.next();
				return ans;
						
	}
	
}
