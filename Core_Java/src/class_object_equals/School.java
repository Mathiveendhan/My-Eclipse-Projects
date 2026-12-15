package class_object_equals;

public class School {

	String name;
	
	School(String name){
		this.name=name;
	}
	public boolean equals(Object obj) {
		School s2=(School)obj;
		return this.name==s2.name;
		
	}
	public static void main(String[] args) {
		School s1=new School("Csi");
		School s2=new School("Csi");
		if(s1.equals(s2)) {
			System.out.println("same");
		}
		else {
			System.out.println("different");
		}
	}
}