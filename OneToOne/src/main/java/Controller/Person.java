package Controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Person {
	@Id
	private int p_id;
	private String p_name;
	private long p_no;

	public int getP_id() {
		return p_id;
	}

	public void setP_id(int p_id) {
		this.p_id = p_id;
	}

	public String getP_name() {
		return p_name;
	}

	public void setP_name(String p_name) {
		this.p_name = p_name;
	}

	public long getP_no() {
		return p_no;
	}

	public void setP_no(long p_no) {
		this.p_no = p_no;
	}
	
	@OneToOne
	private Aadhar a1;

	public Aadhar getA1() {
		return a1;
	}

	public void setA1(Aadhar a1) {
		this.a1 = a1;
	}


}
