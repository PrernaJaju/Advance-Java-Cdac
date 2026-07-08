package com.app.DAO;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.app.model.Course;

public class CourseDAO {
	public static Connection con;
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver found: ");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/course", "root", "pjs123");
			System.out.println("connection done ");
			return con;
		}
    public boolean addCourse(Course c) {

        boolean status = false;

        try {

            PreparedStatement ps =
                    con.prepareStatement("insert into course(course_name,course_duration,fees) values(?,?,?)");

            ps.setString(1,
                    c.getCourseName());

            ps.setString(2,
                    c.getCourseDuration());

            ps.setDouble(3,
                    c.getFees());

            int row = ps.executeUpdate();

            if (row > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // View Courses
    public List<Course> getAllCourses() {

        List<Course> list =
                new ArrayList<>();

        try {

            PreparedStatement ps =
                    con.prepareStatement("select * from course");

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Course c =
                        new Course();

                c.setCourseId(
                        rs.getInt("course_id"));

                c.setCourseName(
                        rs.getString("course_name"));

                c.setCourseDuration(
                        rs.getString("course_duration"));

                c.setFees(
                        rs.getDouble("fees"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteCourse(int id) {

        boolean status = false;

        try {

            String sql =
            "delete from course where course_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            int row =
                    ps.executeUpdate();

            if (row > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public boolean updateCourse(Course c) {

        boolean status = false;

        try {

            String sql =
            "update course set course_name=?,course_duration=?,fees=? where course_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    c.getCourseName());

            ps.setString(2,
                    c.getCourseDuration());

            ps.setDouble(3,
                    c.getFees());

            ps.setInt(4,
                    c.getCourseId());

            int row =
                    ps.executeUpdate();

            if (row > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}