package OppsConcept;

//OVERLOADING

class Addition{
	int add(int a , int b) {
		System.out.println("Integer addition 2 numbers");
		return a + b ;
	}
	
	int add (int a , int b ,int c) {
		System.out.println("Integer addition 3 numbers");
		return a + b + c ;
	}
	
	double add (double a , double b) {
		System.out.println("double addition 2 numbers");
		return a + b ;
	}
	
	double add (double a , double b , double c) {
		System.out.println("double addition 2 numbers");
		return a + b +c ;
    }
}
public class polmorphism1 {

	public static void main(String[] args) {
		
		Addition s = new Addition();
		
		System.out.println(s.add(5,5));
		System.out.println(s.add(5,5,10));
		System.out.println(s.add(5.4,5.6));
		System.out.println(s.add(5.3,5.5 ,5.7));
	}
}

