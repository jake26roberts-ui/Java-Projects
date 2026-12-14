import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class CarFuelSimulation {
	/*
     * Name: Jacob Roberts
     * Class: CS1150 (T/Thu)
     * Due: Dec. 3, 2026
     * Description: Assignment #11
     * This assignment provides an opportunity to work with an array of objects and an object that contains two other objects. The array will hold Car objects and each Car object will contain both an Odometer object and Fuel Gauge object. The code will simulate driving cars until all cars run out of gas.
In the code, perform three tasks:
-	Task 1: Create the Car objects as described below and place them into an array.
-	Task 2: Display the cars at the start of the simulation.
-	Task 3: Simulate driving the cars until all the cars run out of gas.
o	Display the cars in the order in which they run out of gas.
-	Task 4: Display the cars at the end of the simulation.
In this assignment, the completed program contains four classes:
-	Assignment11 – contains main (test program that creates and works with the other 3 classes)
-	Car – represents one car
-	Odometer – represents the odometer in a car
-	Fuel Gauge – represents the fuel gauge in a car

     */

	public static void main(String[] args) throws IOException {
		
		// Create an array of 5 cars
		Car[] cars = new Car[5];
		createCars(cars);
		// Print the cars at the start of the simulation
		System.out.println("Cars at start of simulation:");
		printCars(cars);
		// write those car details to a file
		writeCarDetailsToFile(cars);
		// start the simulation
		System.out.println("All cars are ready - start the simulation");
		simulation(cars);
		// write the car details to a file after the simulation
		System.out.println("Cars at end of simulation:");
		printCars(cars);
		
	}	// end of main method
	
	public static void createCars(Car[] cars) {
			// Create 5 cars (I just watched Shrek)
		cars[0] = new Car("Donkey", "Toyota Tundra", 15.0, 8.0, 34000.0);
		cars[1] = new Car("Fiona", "Audi Q7", 21.0, 10.0, 7110.0);
		cars[2] = new Car("Shrek", "Jeep CJ5", 14.0, 5.0, 11800.0);
		cars[3] = new Car("Farquad", "Smart Car", 42.0, 4.0, 82700.0);
		cars[4] = new Car("Dragon", "Chevy Suburban", 12.0, 30.0, 150245.0);
		
	}
	
	public static void printCars(Car[] cars) {
		System.out.println("-----------------------------------------------------------------------------------------");
		System.out.printf("%-10s %-18s %-10s %-10s %-10s\n", "\nOwner", "Model", "MPG", "Gallons", "Mileage\n");
		
		//Iterate through the cars and get their information
		for (Car car : cars) {
			System.out.printf("%-10s %-18s %-10.2f %-10.2f %-10.2f\n", car.getOwner(), car.getModel(), car.getMpg(), car.getFuelGauge().getGallons(), car.getOdometer().getMileage());
	
		}
		System.out.println();
	}
	
	public static void simulation(Car[] cars) {
		Car[] carsOutOfGas = new Car[cars.length];
		int outOfGasIndex = 0;
		
		boolean allCarsAreEmpty = false;
		while (!allCarsAreEmpty) {
			for (Car car: cars) {
				if (car.getFuelLevel().equals("Has Gas")) {
					double gallonsNeededForIteration = 25.0 / car.getMpg();
					FuelGauge fg = car.getFuelGauge();
					
					if (fg.getGallons() >= gallonsNeededForIteration) {
						fg.updateGallons(gallonsNeededForIteration);
						car.getOdometer().updateMiles(25.0);
					}	// end if statement
					else {
						carsOutOfGas[outOfGasIndex] = car;
						outOfGasIndex++;
						car.setFuelLevel("Empty");
					}	// end else statement
				}	//end if statement
			}	//end for loop
			allCarsAreEmpty = areAllCarsOutOfGas(cars);
		}	// end while loop
		
		System.out.println("The cars ran out of gas in this order: ");
		System.out.println("--------------------------------------------------------------------------------");
		
		for (int i = 0; i < outOfGasIndex; i++) {
			System.out.println("Ran out of gas: " + carsOutOfGas[i].getOwner());
		}
		System.out.println();
	}	// end simulation method
	
	public static boolean areAllCarsOutOfGas(Car[] cars) {
		for (Car car : cars) {
			if (!car.getFuelLevel().equals("Empty")) {
				return false;
			}	// end if statement
		}	// end for loop
		return true;
	}	// end areAllCarsOutOfGas method
	
	public static void writeCarDetailsToFile(Car[] cars) throws IOException {
		File fileName = new File("Assignment11.txt");
		PrintWriter resultsFile = new PrintWriter (fileName);
		
		
		resultsFile.println("Car Details");
		for(int i = 0; i < cars.length; i++) {
			resultsFile.println(cars[i].getOwner());
			resultsFile.println(cars[i].getModel());
			resultsFile.println(cars[i].getMpg());
			resultsFile.println(cars[i].getFuelGauge().getGallons());
			resultsFile.println();
		}	// end of for loop
		
		resultsFile.close();
		
		System.out.println("Find the file here " + fileName.getAbsolutePath());
		System.out.println();
	}	//writeCarDetailstoFile
}	// end of Assignment11 class


class Car {
	private String owner;
	private String model;
	private double mpg;
	private String fuelLevel;
	private Odometer odometer;
	private FuelGauge fuelGauge;
	
	
	public Car(String owner, String model, double mpg, double gallons, double mileage) {
		this.owner = owner;
		this.model = model;
		this.mpg = mpg;
		this.fuelLevel = "Has Gas";
		this.odometer = new Odometer(mileage);
		this.fuelGauge = new FuelGauge(gallons);
	}
		// Create the Getter functions for the private information.
	public String getOwner() {
		return owner;
	}
	
	public String getModel() {
		return model;
	}
	
	public double getMpg() {
		return mpg;
	}
	public String getFuelLevel() {
		return fuelLevel;
	}
	public Odometer getOdometer() {
		return odometer;
	}
	public FuelGauge getFuelGauge() {
		return fuelGauge;
	}
	
	public void setFuelLevel(String fuelLevel) {
		this.fuelLevel = fuelLevel;
	}
	
}	// end of Car class


class FuelGauge {
	private double gallons;
	
	public FuelGauge(double gallons) {
		this.gallons = gallons;
	}
	
	public double getGallons() {
		return gallons;
	}
	
	public void updateGallons(double gallonsUsed) {
		if (gallons >= gallonsUsed) {
			gallons -= gallonsUsed;
		}
		else {
			gallons = 0;
		}
	}
	
	
}

class Odometer {
	private double mileage;
	
	public Odometer(double mileage) {
		this.mileage = mileage;
	}
	
	public double getMileage() {
		return mileage;
	}
	
	public void updateMiles(double milesTraveled) {
		mileage += milesTraveled;
	}
}