package OppsConcept;

	
	    class Bike {
			void run() {
				System.out.println("Bike is Running");
			}
		}
		
		class Start extends Bike{
			void selfstart() {
				System.out.println("Bike is Started");
			}
		}
		
		class Engine extends Start{
			void dualengine() {
				System.out.println("Engine got powered");
			}
		
		public static void main(String[] args) {
			
		    Engine key = new Engine();
		    
			key.dualengine();
		}

	}
	
	public class Inheritance {
		
	public static void main(String[] args) {
		
	    Engine key = new Engine();
	    
	    key.selfstart();
	    key.dualengine();
	    key.run();

	}

}
