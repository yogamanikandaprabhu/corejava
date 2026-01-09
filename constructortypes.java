package PremitiveDataType;

public class constructortypes {
        
	    int id  ;
		String name ;
		
		constructortypes (){
			id = 0;
			name = "";
			System.out.println("Default constructor");
			
		}
		
		constructortypes (int a , String b){
			this. id = a;
			this. name = b;
			System.out.println("parameter constructor");
		}
		
		void show() {
			System.out.println("ID:"+id );
			System.out.println("NAME:"+name );
		}
		
		
		public static void main(String[] args) {
		
			
			constructortypes a1 = new constructortypes();
			a1.show();
			System.out.println("*******************************************************************");
			constructortypes a2 = new constructortypes (9,"prabhu");
			a2.show();
			
			

	}

}
