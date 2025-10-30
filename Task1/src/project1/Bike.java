package project1;

public class Bike extends Vehicle {
	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
		super.startEngine();
		System.out.println("Bike is starting with a self-start or kick.");
		System.out.println("");
	}

	@Override
	public void stopEngine() {
		// TODO Auto-generated method stub
		super.stopEngine();
		System.out.println("Bike engine stops after turning off ignition switch.");
	}

}
