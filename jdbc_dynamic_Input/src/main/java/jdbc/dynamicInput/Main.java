package jdbc.dynamicInput;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "root");
		Statement s = c.createStatement();
		
		// s.execute("create database student");
		// System.out.println("Database created");
		// PreparedStatement ps=c.prepareStatement("create table std_del(id int primary key, name varchar(50), ph_no bigInt)");
		// ps.execute();
		// System.out.println("Table created");
		
		
		Scanner sc = new Scanner(System.in);
		
		// Insert
		// PreparedStatement ps1=c.prepareStatement("insert into std_del
		// values(?,?,?)");
		// System.out.println("Enter Id");
		// int id1=sc.nextInt();
		// ps1.setInt(1, id1);

		// System.out.println("Enter Name");
		// String name1=sc.next();
		// ps1.setString(2, name1);

		// System.out.println("Enter ph_no");
		// long ph1=sc.nextLong();
		// ps1.setLong(3, ph1);

		// ps1.execute();
		// System.out.println("Values inserted");

		// Update
		// PreparedStatement ps2=c.prepareStatement("update std_del set name=? where
		// id=?");
		// System.out.println("Enter name to Update");
		// String name2=sc.next();
		// ps2.setString(1, name2);

		// System.out.println("Enter id");
		// int id2=sc.nextInt();
		// ps2.setInt(2, id2);

		// ps2.executeUpdate();
		// System.out.println("Values updated");

		// Fetch
		// PreparedStatement ps3=c.prepareStatement("select * from std_del where id=?");
		// System.out.println("Enter Id");
		// int id3=sc.nextInt();
		// ps3.setInt(1, id3);
		// ResultSet r=ps3.executeQuery();
		// r.next();
		// System.out.println(r.getInt(1)+" "+r.getString(2)+" "+r.getLong(3));

		// Delete
		// PreparedStatement ps4=c.prepareStatement("delete from std_del where id=?");
		// System.out.println("Enter id");
		// int id4=sc.nextInt();
		// ps4.setInt(1, id4);
		// ps4.execute();
		// System.out.println("delete values");
		c.close();
	}
}