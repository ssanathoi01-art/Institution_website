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


@WebServlet("/UpdateStudent")
public class UpdateStudent extends HttpServlet 
{
	String id=null;
	String name=null;
	String experience=null;
	String language=null;
	ResultSet res=null;
	PreparedStatement pstmt=null;
	Connection con=null;
	String url="jdbc:mysql://localhost:3306/learners";
	String userid="root";
	String password="system";
	
	public void init()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load success");
		}
		catch(Exception e)
		{
			System.out.println("Driver load failed");
		}
		
		try
		{
			con=DriverManager.getConnection(url,userid,password);
			System.out.println("Connection success");
		}
		catch(Exception e)
		{
			System.out.println("Connection failed");
		}
	}
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try
		{
			
			id=request.getParameter("student_id");
			name=request.getParameter("student_name");
			experience=request.getParameter("student_experience");
			language=request.getParameter("student_language");
			
			pstmt=con.prepareStatement("UPDATE designers SET name=?,experience=?,language=? WHERE id=?");
			
			
			pstmt.setString(1,name);
			pstmt.setString(2,experience);
			pstmt.setString(3,language);
			pstmt.setString(4,id);
		
			int row=pstmt.executeUpdate();
				
			response.sendRedirect("success.html");
		}
		catch(Exception e)
		{
			response.sendRedirect("fail.html");
		}
	}
}