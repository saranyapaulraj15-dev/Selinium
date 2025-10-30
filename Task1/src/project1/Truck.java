package project1;

public class Truck extends Vehicle {
	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		super.startEngine();
		System.out.println("Truck is starting with a heavy-duty engine.");

		System.out.println("");
	}

	@Override
	public void stopEngine() {
		// TODO Auto-generated method stub
		super.stopEngine();
		System.out.println("Truck engine stops with air brake system.");
	}

}
