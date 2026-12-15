package jdbc_CRUD_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Sample {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee3", "root", "Mysql@007");
		//to check database connection established or not
		//System.out.println("Connection Established");
		Statement s=c.createStatement();
		
		
		//to create database in mysql
//		s.execute("create database employee3");
//		System.out.println("database created");
		
		// table creation in database
//		s.execute("create table emp_data3(id int primary key,name varchar(20))");
//		System.out.println("Table created");
		
		//insert values
//		s.execute("insert into emp_data3 values(101,'abdul'),(102,'ram'),(103,'ganesha'),(104,'radha')");
//		System.out.println("value inserted");
		
		//update values
//		s.execute("update emp_data3 set name='shiva' where id=101");
//		System.out.println("values updated");
		
		
		//delete values
//		s.execute("delete from emp_data3 where id=103");
//		System.out.println("values deleted");
		
		c.close();
		
	}
}
