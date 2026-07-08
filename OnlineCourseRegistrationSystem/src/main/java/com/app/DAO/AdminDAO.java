package com.app.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.app.model.Admin;

public class AdminDAO {

	public static Connection con;
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver found: ");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/course", "root", "pjs123");
			System.out.println("connection done ");
			return con;
		}

    public Admin loginAdmin(String email,
                            String password) {

        Admin admin = null;

        try {


            PreparedStatement ps =
                    con.prepareStatement("select * from admin where email=? and password=?");

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                admin = new Admin();

                admin.setId(rs.getInt("id"));

                admin.setEmail(rs.getString("email"));

                admin.setPassword(rs.getString("password"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        

        return admin;
    }
}