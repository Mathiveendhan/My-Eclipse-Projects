package Controller;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Trainer {

	private String T_name;

	@Id
	private int T_id;

	private double sal;

	public String getT_name() {
		return T_name;
	}

	public void setT_name(String t_name) {
		T_name = t_name;
	}

	public int getT_id() {
		return T_id;
	}

	public void setT_id(int t_id) {
		T_id = t_id;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	@ManyToMany
	List<Student> l1;

	public List<Student> getL1() {
		return l1;
	}

	public void setL1(List<Student> l1) {
		this.l1 = l1;
	}
}