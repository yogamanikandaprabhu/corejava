package PremitiveDataType;
import java.util.Scanner;

public class OperatorTypes {

	public static void main(String[] args) {
		
		Scanner x = new Scanner(System.in);
		
		System.out.println("enter a value:");
		int a = x.nextInt();
		
		System.out.println("enter a value:");
        int b = x.nextInt();
        
        
        System.out.println("ADDITION:"+(a+b));
        System.out.println("SUBRACTION:"+(a-b));
        System.out.println("MULTIPLICATION:"+(a*b));
        System.out.println("DIVISION:"+(a/b));
        System.out.println("MODULO:"+(a%b));

        x.close();
	}
  
}
