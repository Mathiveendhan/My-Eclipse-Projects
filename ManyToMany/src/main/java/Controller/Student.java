package Controller;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Student {

	@Id
	private int S_id;
	private String S_name;
	private char S_sec;

	public int getS_id() {
		return S_id;
	}

	public void setS_id(int s_id) {
		S_id = s_id;
	}

	public String getS_name() {
		return S_name;
	}

	public void setS_name(String s_name) {
		S_name = s_name;
	}

	public char getS_sec() {
		return S_sec;
	}

	public void setS_sec(char s_sec) {
		S_sec = s_sec;
	}

	@ManyToMany
	List<Trainer> l1;

	public List<Trainer> getL1() {
		return l1;
	}

	public void setL1(List<Trainer> l1) {
		this.l1 = l1;
	}
}