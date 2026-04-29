//package p1;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
///**
// * Servlet implementation class StudentDetails
// */
//@WebServlet("/StudentDetails")
//public class StudentDetails extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//
//    /**
//     * Default constructor. 
//     */
//    public StudentDetails() {
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}
//
//}






package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


@WebServlet("/StudentDetails")
public class StudentDetails extends HttpServlet 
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
			id=request.getParameter("student_id");//id=002
			pstmt=con.prepareStatement("SELECT * FROM designers WHERE ID=?");
			
			pstmt.setString(1, id);
			res=pstmt.executeQuery();
			
//			while(res.next()==true)
//			{
//				id=res.getString("id");// or (1)
//				name=res.getString("name");//(2)
//				experience=res.getString("experience"); //(3)
//				language=res.getString("language");  //(4)
//				
//			}
//			PrintWriter pw=response.getWriter();
//			pw.println(id+" "+name+" "+experience+" "+language);
//		}
//		
			
			
			if(res.next()==true)
			{
				id=res.getString("id");// or (1)
				name=res.getString("name");//(2)
				experience=res.getString("experience"); //(3)
				language=res.getString("language");  //(4)
				
				PrintWriter pw=response.getWriter();
				pw.println(id+" "+name+" "+experience+" "+language);
				
			}
			else {
			PrintWriter pw=response.getWriter();
			pw.println("No datas found!");
			}
		}
		
		
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
