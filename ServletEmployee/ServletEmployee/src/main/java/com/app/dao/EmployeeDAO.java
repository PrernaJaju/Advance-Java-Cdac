package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.app.model.Employee;
import com.mysql.cj.protocol.Resultset;

public class EmployeeDAO {
	public static Connection getConnection()throws ClassNotFoundException,SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver found");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","");
		System.out.println("connction established");
		
		return con;
	}
	
	public static int employeeRegistration(Employee e)throws ClassNotFoundException,SQLException {
		int i=0;
		try {
			
			System.out.println("e= "+e);
			Connection con=getConnection();
			
			PreparedStatement pstmt=con.prepareStatement("insert into employeee(firstname,password,email,gender,age)"
					+ "values(?,?,?,?,?)");
			
			pstmt.setString(1, e.getFirstname());
			pstmt.setString(2, e.getPassword());
			pstmt.setString(3, e.getEmail());
			pstmt.setString(4, e.getGender());
			pstmt.setString(5, e.getAge());
			i = pstmt.executeUpdate();

			System.out.println("Record Inserted");

			con.close();
		}
		catch(Exception e1) 
		{

			e1.printStackTrace();
		}

		return i;
	}
	
	public static boolean validateEmployee(Employee e) throws ClassNotFoundException, SQLException {
		Connection con=getConnection();
		PreparedStatement pstmt=con.prepareStatement("select *from employeee where email=? and password=?");
		pstmt.setString(1, e.getEmail());
		pstmt.setString(2, e.getPassword());
		ResultSet rs=pstmt.executeQuery();
		boolean ans=rs.next();
		return ans;
		}

}
