package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.app.model.Student;

public class StudentDAO {
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver found: ");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/stud", "root", "pjs123");
		System.out.println("connection done ");
		return con;
	}
	
	public static int studentRegistration(Student s) throws ClassNotFoundException, SQLException {
		int i=0;
		Connection con = getConnection();
		
		PreparedStatement pstmt = con.prepareStatement
		("insert into student(prn,name,sub1,sub2,sub3,sub4,sub5,total ,percent,result) values(?,?,?,?,?,?,?,?,?,?)");
		pstmt.setString(1,s.getPrn());
		pstmt.setString(2,s.getName());
		pstmt.setString(3,s.getSub1());
		pstmt.setString(4,s.getSub2());
		pstmt.setString(5,s.getSub3());
		pstmt.setString(6,s.getSub4());
		pstmt.setString(7,s.getSub5());
		pstmt.setString(8,s.getTotal());
		pstmt.setString(9, s.getPercent());
		pstmt.setString(10,s.getResult());
		
		i= pstmt.executeUpdate();
		return i;
	}
	
	public static Student getStudentByPrn(String prn)
	        throws ClassNotFoundException, SQLException {

	    Connection con = getConnection();

	    PreparedStatement pstmt = con.prepareStatement("select * from student where prn=?");

	    pstmt.setString(1, prn);
	    ResultSet rs = pstmt.executeQuery();

	    Student s = null;
	    if (rs.next()) {

	        s = new Student();

	        s.setPrn(rs.getString("prn"));
	        s.setName(rs.getString("name"));
	        s.setSub1(rs.getString("sub1"));
	        s.setSub2(rs.getString("sub2"));
	        s.setSub3(rs.getString("sub3"));
	        s.setSub4(rs.getString("sub4"));
	        s.setSub5(rs.getString("sub5"));
	        s.setTotal(rs.getString("total"));
	        s.setPercent(rs.getString("percent"));
	        s.setResult(rs.getString("result"));
	    }
	    
	    con.close();

	    return s;
	}
	
}
