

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
import java.sql.SQLException;


@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   String firstName = request.getParameter("firstName");
	   String lastName = request.getParameter("lastName");
	   String email = request.getParameter("email");
	   String password1 = request.getParameter("password");
	   try {
	   Class.forName("com.mysql.cj.jdbc.Driver");
	   String url = "jdbc:mysql://localhost:3307/register";
	   String user="root";
	   String password = "Admin123";
	   Connection connect = DriverManager.getConnection(url,user,password);
	   String Sql = "INSERT INTO users (first_name, last_name, email, password)"
	   		+ "VALUES (?,?,?,?)";
	   PreparedStatement pstmt = connect.prepareStatement(Sql);
	   pstmt.setString(1,firstName);
	   pstmt.setString(2,lastName);
	   pstmt.setString(3,email);
	   pstmt.setString(4,password1);
      int rowaffected = pstmt.executeUpdate();
      PrintWriter writer = response.getWriter();
      if(rowaffected !=0) {
    	  writer.println("<h1>Registration Success</h1>");
    	  
      }else {
    	  writer.println("<h1>Registration Success</h1>");
      }
      pstmt.close();
      connect.close();
	   }
	   catch(ClassNotFoundException e) {
		   e.printStackTrace();
	   }
	   catch(SQLException e) {
		   
		   e.printStackTrace();
	   }
	  
	
	}

}
