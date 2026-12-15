package Controller;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Trainer {
	@Id
	private int T_id;
	private String T_name;
	private double T_sal;

	public int getT_id() {
		return T_id;
	}

	public void setT_id(int t_id) {
		T_id = t_id;
	}

	public String getT_name() {
		return T_name;
	}

	public void setT_name(String t_name) {
		T_name = t_name;
	}

	public double getT_sal() {
		return T_sal;
	}

	public void setT_sal(double d) {
		T_sal = d;
	}

	@OneToMany
	List<Student> l1;

	public List<Student> getL1() {
		return l1;
	}

	public void setL1(List<Student> l1) {
		this.l1 = l1;
	}

}
