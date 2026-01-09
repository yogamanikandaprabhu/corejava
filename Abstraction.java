package OppsConcept;

abstract class Fruits{
	
	abstract void Diffruits();
	
	void Juice() {
		System.out.println("juice are made up of diff types of fruits");
	}
}

class Mixjuicer extends Fruits{
	
	void Diffruits() {
		System.out.println("there are diff kinds fruits");
	}
}
public class Abstraction {

	public static void main(String[] args) {
		
		Mixjuicer s = new Mixjuicer();
		
		s.Diffruits();
		s.Juice();
	}

}
