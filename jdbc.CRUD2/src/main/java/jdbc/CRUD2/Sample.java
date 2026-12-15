package jdbc.CRUD2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Sample {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee2", "root", "Mysql@007");
		//to check database connection established or not
		//System.out.println("Connection Established");
		Statement s=c.createStatement();
		
		
		//to create database in mysql
//		s.execute("create database employee2");
//		System.out.println("database created");
		
		// table creation in database
//		s.execute("create table emp_data2(id int primary key,name varchar(20))");
//		System.out.println("Table created");
		
		//insert values
//		s.execute("insert into emp_data2 values(101,'abdul'),(102,'ram'),(103,'ganesha'),(104,'radha')");
//		System.out.println("value inserted");
		
		//update values
//		s.execute("update emp_data2 set name='shiva' where id=101");
//		System.out.println("values updated");
		
		
		//delete values
//		s.execute("delete from emp_data2 where id=103");
//		System.out.println("values deleted");
		
		c.close();
		
	}
}
