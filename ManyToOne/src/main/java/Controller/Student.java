package Controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Student {
	private String S_name;
	@Id
	private int S_id;
	private char S_sec;

	public String getS_name() {
		return S_name;
	}

	public void setS_name(String s_name) {
		S_name = s_name;
	}

	public int getS_id() {
		return S_id;
	}

	public void setS_id(int s_id) {
		S_id = s_id;
	}

	public char getS_sec() {
		return S_sec;
	}

	public void setS_sec(char s_sec) {
		S_sec = s_sec;
	}
	
	@ManyToOne
	private Trainer t1;

	public Trainer getT1() {
		return t1;
	}

	public void setT1(Trainer t1) {
		this.t1 = t1;
	}

}
