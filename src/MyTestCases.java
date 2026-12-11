import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCases {
	WebDriver driver = new ChromeDriver();
	Connection con ;
	Statement stmt ;
	ResultSet rs ;
	
	@BeforeTest
	public void MySetup() throws SQLException {
		con =DriverManager.getConnection("jdbc:mysql://localhost:3306/classicmodels","root","Nnn123321@");
	}
	@Test (priority=1,enabled =true)
	public void AddDataToMyDataBase() throws SQLException {
		String query=" INSERT INTO customers (customerNumber,customerName, contactLastName, contactFirstName, phone, addressLine1, city, country) \r\n"
				+ "VALUES (49994,'TechCorp', 'Doe', 'John', '+1-555-1234567', '123 Tech Ave', 'Silicon Valley', 'USA')";
		stmt =con.createStatement();
		int roweffect= stmt.executeUpdate(query);
		System.out.println(roweffect);
	}
	@Test (priority=2)
	public void UpdateData() throws SQLException {
		String query="Update customers set contactFirstName = 'dodo' where customerNumber=49994 ";
		stmt =con.createStatement();
		int roweffect= stmt.executeUpdate(query);
		System.out.println(roweffect);
	}
	@Test (priority=4)
	public void DeleteData() throws SQLException {
		String query="delete from customers where customerNumber=49994 ";
		stmt =con.createStatement();
		int roweffect= stmt.executeUpdate(query);
		System.out.println(roweffect);
	}
	@Test (priority=3)
	public void ReadData() throws SQLException {
		String query="select * from customers where customerNumber=49994 ";
		stmt =con.createStatement();
		rs=stmt.executeQuery(query);
		
		while (rs.next()) {
			String customerNumberInDataBase=rs.getString("customerNumber");
			String customerFirstNameInDataBase=	rs.getString("contactFirstName");
			System.out.println(customerNumberInDataBase);
			System.out.println(customerFirstNameInDataBase);
		}
		
		
	}


}
