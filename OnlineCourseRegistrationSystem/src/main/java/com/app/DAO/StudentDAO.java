package com.app.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.app.model.Student;

public class StudentDAO {

	public static Connection con;
	
public static Connection getConnection() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver found: ");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/course", "root", "pjs123");
		System.out.println("connection done ");
		return con;
	}
	public boolean registerStudent(Student s) throws SQLException {

		boolean status=false;
		 try {
		        if (con == null) {
		            con = getConnection();
		        }

			PreparedStatement ps=con.prepareStatement("insert into student(name,email,password,mobile) values(?,?,?,?)");

			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getPassword());
			ps.setString(4, s.getMobile());

			int row = ps.executeUpdate();

			if(row > 0){
			    status = true;
			}
		}
		 catch (Exception e) {
		        e.printStackTrace();
		    }
		 
			return status;	
	}

	public Student loginStudent(String email,String password) {

		Student s=null;

		try {


			PreparedStatement ps=con.prepareStatement("select * from student where email=? and password=?");

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs=ps.executeQuery();

			if(rs.next()) {

				s=new Student();

				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setPassword(rs.getString("password"));
				s.setMobile(rs.getString("mobile"));
			}

		}catch(Exception e) {
			e.printStackTrace();
		}

		return s;
	}
}