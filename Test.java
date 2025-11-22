package jdbc01;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Step 1");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbsdb","root","Chetan9503");
		System.out.println("Step 2");
		
		Statement st=con.createStatement();
		
		int a= st.executeUpdate("insert into student( id,sname,city) values(103,'chetan','anku')");
		
		if(a>0)
		{
			System.out.println("Data inserted");
			
			
		}else
		{
			System.out.println("Data not inserted");
		}	
			
	}

}
