package Controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	private String E_name;
	@Id
	private int E_id;

	public String getE_name() {
		return E_name;
	}

	public void setE_name(String e_name) {
		E_name = e_name;
	}

	public int getE_id() {
		return E_id;
	}

	public void setE_id(int e_id) {
		E_id = e_id;
	}

	public double getE_sal() {
		return E_sal;
	}

	public void setE_sal(double e_sal) {
		E_sal = e_sal;
	}

	private double E_sal;
}
