package project1;

public class Car extends Vehicle {
	public void startEngine() {

		super.startEngine();
		System.out.println("Car is starting with a key ignition.");

		System.out.println("");

	}

	@Override
	public void stopEngine() {

		super.stopEngine();
		System.out.println("Car engine stops after turning off the key.");
	}

}
