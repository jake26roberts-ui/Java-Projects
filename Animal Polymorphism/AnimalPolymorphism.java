import java.io.IOException;
import java.io.File;
import java.util.Scanner;

public class AnimalPolymorphism {
	/*
     * Name: Jacob Roberts
     * Class: CS1150 (T/Thu)
     * Due: Dec. 10, 2026
     * Description: Assignment #12
     * This assignment is an opportunity to work with objects using inheritance and polymorphism. Write a program that creates one superclass 
     * (parent), several subclasses (children), and use polymorphism. Write code to create the following hierarchy in your program:
     * Superclass: Animal
     * Sublasses of Animal: Bear, Elephant, Monkey, Sloth.
     * 
     * The code will perform actions on these objects and display information proving you have properly used inheritance and polymorphism. 
     * Use the provided file Animals.txt to test your code.
	*/
	public static void main(String[] args) throws IOException {
		// Setup the file reference and Scanner to read from Animals.txt
		File inputFileName = new File("Animals.txt");
		
		Scanner inputFile = new Scanner(inputFileName);
		
		// Create an array that reads the animals from the file
		int numAnimals = inputFile.nextInt();
		Animal[] animals = new Animal[numAnimals];
		
		// Iterate through the file to read each animal's information and fill the array out
		for (int i = 0; i < numAnimals; i++) {
			String type = inputFile.next();
			String name = inputFile.next();
			String food = inputFile.next();
			int weight = inputFile.nextInt();
			int sleep = inputFile.nextInt();
			String location = inputFile.nextLine().trim();
			
			// Create the appropriate animal object based on the type
			if (type.equals("Bear")) {
				animals[i] = new Bear(name, food, weight, sleep, location);
			} else if (type.equals("Elephant")) {
				animals[i] = new Elephant(name, food, weight, sleep, location);
			} else if (type.equals("Monkey")) {
				animals[i] = new Monkey(name, food, weight, sleep, location);
			} else if (type.equals("Sloth")) {
				animals[i] = new Sloth(name, food, weight, sleep, location);
			}
		}	
		// Close the input file after reading all the animals
		inputFile.close();
		
		// Iterate through the animals array to display each animal's type, details, and actions.
		for (int i = 0; i < animals.length; i++) {
			if (animals[i] instanceof Bear) {
				System.out.println("Animal[" + i + "] is a Bear");
			}
			else if (animals[i] instanceof Elephant) {
				System.out.println("Animal[" + i + "] is a Elephant");
			}
			else if (animals[i] instanceof Monkey) {
				System.out.println("Animal[" + i + "] is a Monkey");
			}
			else if (animals[i] instanceof Sloth) {
				System.out.println("Animal[" + i + "] is a Sloth");
			}
			
			
			System.out.println(animals[i].toString());
			animals[i].eat();
			animals[i].sleep();
			animals[i].swim();
			System.out.println();
		}
		
	}	// end of main method
	

}	// end of main class

class Animal {
	private String name;
	private String food;
	private int weight;
	private int sleep;
	private String location;
	
	// Constructor for the Animal class that initializes name, food, weight, sleep and their location.
	public Animal(String name, String food, int weight, int sleep, String location) {
		this.name = name;
		this.food = food;
		this.weight = weight;
		this.sleep = sleep;
		this.location = location;
	}
	
	//Getter method for the animal's name.
	public String getName() {
		return name;
	}
	
	//Getter method for the animal's food.
	public String getFood() {
		return food;
	}
	//Getter method for the animal's weight.
	public int getWeight() {
		return weight;
	}
	//Getter method for the animal's sleep time.
	public int getSleep() {
		return sleep;
	}
	//Getter method for the animal's location.
	public String getLocation() {
		return location;
	}
	
	// Displays the generic eating message for Animal
	public void eat() {
		System.out.println("Animal is eating");
	}
	
	// Displays the generic sleeping message for Animal
	public void sleep() {
		System.out.println("Animal is sleeping - do not disturb");
	}
	
	//Displays the generic swimming message for Animal
	public void swim() {
		System.out.println("Animal is swimming");
	}
	
	
} // end of Animal class

class Bear extends Animal {
	// Constructor for the Bear class that initializes fields using the Animal constructor.
	public Bear(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
	}
	
	//Overrides the eat method to display what the Bear is eating
	@Override
	public void eat() {
		System.out.println("Bear is eating " + getFood());
	}
	
	//Overrides the sleep method to display how many hours the Bear is sleeping
	@Override
	public void sleep() {
		System.out.println("Bear is sleeping " + getSleep() + " hours");
	}
	
	// Overrides the swim method to display that the Bear is swimming
	@Override
	public void swim() {
		System.out.println("Bear is swimming");
	}
	
	// Overrides the toString method that returns the Bear's details.
	@Override
	public String toString() {
		
		return "Bear: Name: " + getName() + " - Weighs: " + getWeight() + " lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
	
} // end of Bear class

class Elephant extends Animal {
	// Constructor for the Elephant class that initializes fields using the Animal constructor.
	public Elephant(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
	}
	
	// Overrides the sleep method to display how many hours the Elephant is sleeping.
	@Override
	public void sleep() {
		System.out.println("Elephant is sleeping " + getSleep() + " hours");
	}
	
	// Overrides the toString method that returns the Elephant's details.
	@Override
	public String toString() {
		
		return "Elephant: Name: " + getName() + " - Weighs: " + getWeight() + " lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
	
	
} // end of Elephant class

class Monkey extends Animal {
	// Constructor for the Monkey class that initializes fields using the Animal constructor.
	public Monkey(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
	}
	
	// Overrides eat method that displays what the Monkey is eating.
	@Override
	public void eat() {
		System.out.println("Monkey is eating " + getFood());
	}
	
	// Overrides the swim method that displays that the Monkey is swimming.
	@Override
	public void swim() {
		System.out.println("Monkey is swimming");
	}
	
	// Overrides the toString method that returns the Monkey's details.
	@Override
	public String toString() {
		return "Monkey: Name: " + getName() + " - Weighs: " + getWeight() + " lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
	
	
} // end of Monkey class

class Sloth extends Animal {
	// Constructor for the Sloth class that initializes fields using the Animal constructor.	
	public Sloth(String name, String food, int weight, int sleep, String location) {
		super(name, food, weight, sleep, location);
	}
	// Overrides the toString method that returns the Sloth's details.
	@Override
	public String toString() {
		return "Sloth: Name: " + getName() + " - Weighs: " + getWeight() + " lbs - Sleeps: " + getSleep() + " hours - Location: " + getLocation();
	}
	
	
} // end of Sloth class

