package PremitiveDataType;
import java.util.Scanner;

public class ElseIfCondition {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter The Mark:");
		int mark = scan.nextInt();
			
		if(mark>=90) {
			System.out.println("grade : O");
		}
		else if(mark>=80) {
			System.out.println("grade : A");
		}
		else if(mark>=70) {
			System.out.println("grade : B");
		}
		else if(mark>=60) {
			System.out.println("grade : C");
		}
		else  {
			System.out.println("grade : U");
		}
		scan.close();
	}

}
