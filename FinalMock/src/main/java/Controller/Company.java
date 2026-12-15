package Controller;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Company {
	private String C_name;
	@Id
	private int C_id;
	private String C_address;

	public String getC_name() {
		return C_name;
	}

	public void setC_name(String c_name) {
		C_name = c_name;
	}

	public int getC_id() {
		return C_id;
	}

	public void setC_id(int c_id) {
		C_id = c_id;
	}

	public String getC_address() {
		return C_address;
	}

	public void setC_address(String c_address) {
		C_address = c_address;
	}

	@OneToMany
	List<Employee> l1;

	public List<Employee> getL1() {
		return l1;
	}

	public void setL1(List<Employee> l1) {
		this.l1 = l1;
	}

}
