package OppsConcept;

interface Vehicle {
     void start();
     void stop();
}


class Car implements Vehicle {
	
	public void start() {
		System.out.println("car is start");
	}
	
	public void stop() {
		System.out.println("car is stop");
	}
}