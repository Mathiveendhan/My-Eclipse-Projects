package Controller;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class labour {
	@Id
	private int labour_id;
	private String labour_name;
	public int getLabour_id() {
		return labour_id;
	}
	public void setLabour_id(int labour_id) {
		this.labour_id = labour_id;
	}
	public String getLabour_name() {
		return labour_name;
	}
	public void setLabour_name(String labour_name) {
		this.labour_name = labour_name;
	}
	public int getLabour_batch() {
		return labour_batch;
	}
	public void setLabour_batch(int labour_batch) {
		this.labour_batch = labour_batch;
	}
	private int labour_batch;
	
}
