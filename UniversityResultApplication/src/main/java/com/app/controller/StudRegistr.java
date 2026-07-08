package com.app.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import com.app.dao.StudentDAO;
import com.app.model.Student;

/**
 * Servlet implementation class StudRegistr
 */

@WebServlet("/StudRegistr")
public class StudRegistr extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudRegistr() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw= response.getWriter();

		String prn=request.getParameter("prn");
		String name=request.getParameter("name");
		String sub1=request.getParameter("sub1");
		String sub2=request.getParameter("sub2");
		String sub3=request.getParameter("sub3");
		String sub4=request.getParameter("sub4");
		String sub5=request.getParameter("sub5");

		Student s=new Student();
		s.setPrn(prn);
		s.setName(name);
		s.setSub1(sub1);
		s.setSub2(sub2);
		s.setSub3(sub3);
		s.setSub4(sub4);
		s.setSub5(sub5);

		
		int s1= Integer.parseInt(sub1);
		int s2= Integer.parseInt(sub2);
		int s3= Integer.parseInt(sub3);
		int s4= Integer.parseInt(sub4);
		int s5= Integer.parseInt(sub5);
		
		int total = s1+s2+s3+s4+s5;
		
		double percent= total/5;
		
		String result=null ;
		if(s1< 40 || s2<40|| s3< 40 || s4< 40 || s5<40) {
			result="Fail";
		}
		else {
			result="Pass";
		}
		
		s.setTotal(String.valueOf(total));
		s.setPercent(String.valueOf(percent));
		s.setResult(result);
		
		 try {
		        int i = StudentDAO.studentRegistration(s);

		        if (i > 0) {
		            pw.write("Student Inserted Successfully");
		        } else {
		            pw.write("Insertion Failed");
		        }
		 }catch (Exception e){
			 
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
