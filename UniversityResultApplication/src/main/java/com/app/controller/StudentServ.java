package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import com.app.dao.StudentDAO;
import com.app.model.Student;

/**
 * Servlet implementation class StudentServ
 */
@WebServlet("/StudentServ")
public class StudentServ extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServ() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		        String prn =request.getParameter("prn");
		        try {
		            Student s =
		                StudentDAO.getStudentByPrn(prn);
		            if (s != null) {
		                HttpSession session= request.getSession();
		                session.setAttribute("student", s);
		                response.sendRedirect("result.jsp");
		            } 
		            else {
		                response.getWriter().write("Invalid PRN");
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
}
			

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
