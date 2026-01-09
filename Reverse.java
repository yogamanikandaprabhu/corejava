package reverse;

public class Reverse {

	
	   public static void main(String[] args) {
		
		  String name = "yogamanikanda prabhu";
		  String reversed ="";
		
		  
		  
	for(int a = name.length()-1;a>=0;a--) {
		reversed = reversed + name.charAt(a);
	}
	System.out.println("original string name:"+ name);
	System.out.println("reversed string name:"+reversed);
	}

}
