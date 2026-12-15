package Controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	private int stu_id;
	private String stu_name;
	private char stu_sec;

	public int getStu_id() {
		return stu_id;
	}

	public void setStu_id(int stu_id) {
		this.stu_id = stu_id;
	}

	public String getStu_name() {
		return stu_name;
	}

	public void setStu_name(String stu_name) {
		this.stu_name = stu_name;
	}

	public char getStu_sec() {
		return stu_sec;
	}

	public void setStu_sec(char stu_sec) {
		this.stu_sec = stu_sec;
	}

}