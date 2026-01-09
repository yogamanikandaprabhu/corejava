package OppsConcept;

public class Encapsulation {

	public static void main(String[] args) {
		
		Student s = new Student();
		
		
		s.setname("ymprabhu");
		s.setdept("ECE");
		s.setid(60);
		s.setage(23);
		
		System.out.println("ID:"+s.getage());
		System.out.println("NAME:"+s.getname());
		System.out.println("DEPT:"+s.getdept());
		System.out.println("AGE:"+s.getage());

	}

}
