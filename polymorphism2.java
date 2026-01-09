package OppsConcept;

//OVERRIDEING

class Cricket{
	void Player() {
		System.out.println("Rohit Sharma is a batsman");
	}
}

class Cricketer extends Cricket{
	void Player() {
		System.out.println("Rohit Sharma is also bolwer");
	}
}

class Crickerter1 extends Cricketer  {
	void Player() {
		System.out.println("Rohit Sharma is a best player");
	}
}

public class polymorphism2 {

	public static void main(String[] args) {
		
		Crickerter1 obj1 = new Crickerter1();
		obj1.Player();
		
		Cricket obj2 = new Cricket();
		obj2.Player();
		
		
		
	}

}
