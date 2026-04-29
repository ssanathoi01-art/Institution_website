package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class TeacherRegister
 */
@WebServlet("/TeacherRegister")
public class TeacherRegister extends HttpServlet {
	String id=null;
	String name=null;
	String qualification=null;
	String subject=null;
	String experience=null;
	
	String url="jdbc:mysql://localhost:3306/coaching";
	String username="root";
	String password="system";
	Connection con=null;
	PreparedStatement pstmt=null;
	ResultSet res=null;
	
	public void init() {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver loaded successfully!");
	}catch(Exception e) {
		System.err.println("Driver loaded fail!");
	}
	
	
	try {
		con=DriverManager.getConnection(url,username,password);
		System.out.println("Driver connected successfully");
		
	}catch(Exception e) {
		System.out.println("connection failed!");
	}
	
	}
	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try {
			id=request.getParameter("teacher_id");
			name=request.getParameter("teacher_name");
			experience=request.getParameter("teacher_experience");
			qualification=request.getParameter("teacher_qualification");
			subject=request.getParameter("teacher_subject");
			
			pstmt=con.prepareStatement("INSERT INTO  credentials VALUES(?,?,?,?,?)");
			
			pstmt.setString(1,id);
			pstmt.setString(2,name);
			pstmt.setString(3,experience);
			pstmt.setString(4,qualification);
			pstmt.setString(5,subject);
			
			int rows=pstmt.executeUpdate();
			
			response.sendRedirect("success.html");

		}catch(Exception e) {
			response.sendRedirect("fail.html");
		}
	
	
	}
}
