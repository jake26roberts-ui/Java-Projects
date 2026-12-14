
public class SkiResorts {
	/* 
	*Name: Jacob Roberts
	* Class: CS1150 (T/Thu)
	* Due: Oct 29, 2026
	* Description: Assignment #8
	* In this assignment you will learn to use arrays and perform several operations on the arrays. This
	assignment will also give you a brief introduction to using a class and creating objects.
	Write a program that creates two arrays:
		• The 1ST array stores ski resort names
		• The 2nd array stores snowfall amounts, where each snowfall amount corresponds to the ski
	resort at the same index in the first array.
	Use only the ski resorts and snowfall amounts provided in the table below.
	Do not use any additional values.
	*/
	public static void main(String[] args) {

        // Create an array containing the names of the seven ski resorts
        String[] resorts = {"Vail", "Steamboat", "Wolf Creek", "Keystone", "Breckenridge", "Telluride", "Purgatory"};

        // Create an array containing the yearly snowfall amounts for each resort
        // Each snowfall amount corresponds to the resort at the same index
        double[] snowAmounts = {189.2, 154.4, 430.2, 159.9, 184.6, 167.7, 260.2};

        // Display the snowfall amounts for all ski resorts
        displaySnowfallAmounts(resorts, snowAmounts);

        // Calculate the total snowfall and store the returned value
        double totalSnowfall = computeTotalSnowfall(snowAmounts);

        // Display the total snowfall
        System.out.printf("\nTotal snowfall for all resorts is %.2f\n", totalSnowfall, " inches");

        // Calculate the average snowfall and store the returned value
        double averageSnowfall = computeAverageSnowfall(snowAmounts);

        // Display the average snowfall
        System.out.printf("Average snowfall for all resorts is %.2f\n", averageSnowfall, " inches");

        // Find the index of the resort with the most snowfall
        int resortWithMostSnowfall = findResortWithMostSnowfall(snowAmounts);

        // Display the resort name and its snowfall amount
        if (resortWithMostSnowfall != -1) {
            System.out.println("\nSki resort with most snow is " + resorts[resortWithMostSnowfall] + " with " + snowAmounts[resortWithMostSnowfall] + " inches per year");
        }	// end if statement

        // Display the resorts whose snowfall is above the average
        System.out.println("\nResorts with above-average snowfall:");
        displayResortsWithAboveAverageSnowfall(resorts, snowAmounts, averageSnowfall);

        // Create an array that can store five Dog objects
        Dog[] dogArray = new Dog[5];

        // Create five different Dog objects with names and barking sounds
        Dog dog1 = new Dog("Rover", "woof woof");
        Dog dog2 = new Dog("Max", "arf arf arf");
        Dog dog3 = new Dog("Tiny", "yap yap yap");
        Dog dog4 = new Dog("Trooper", "ruff ruff ruff");
        Dog dog5 = new Dog("Magoo", "bow wow bow wow");

        // Place each Dog object into the array
        dogArray[0] = dog1;
        dogArray[1] = dog2;
        dogArray[2] = dog3;
        dogArray[3] = dog4;
        dogArray[4] = dog5;

        // Make each dog in the array bark
        makeDogsBark(dogArray);

    } // end main


    // Accepts the resort names and snowfall amounts
    // Displays each resort and its yearly snowfall in a table
    public static void displaySnowfallAmounts(String[] resorts, double[] snowAmounts) {

        System.out.println("-----------------------------------------------");
        System.out.printf("%-20s %s\n", "Resort", "Yearly Snowfall");
        System.out.println("-----------------------------------------------");

        // Loop through the arrays and display each resort with its snowfall
        for (int i = 0; i < resorts.length; i++) {
            System.out.printf("%-20s %.2f\n", resorts[i], snowAmounts[i]);
        }	// end for loop

    } // end displaySnowfallAmounts


    // Calculates and returns the total snowfall across all ski resorts
    public static double computeTotalSnowfall(double[] snowAmounts) {

        // Initialize the total snowfall to zero
        double total = 0;

        // Add each snowfall amount to the total
        for (int i = 0; i < snowAmounts.length; i++) {
            total += snowAmounts[i];
        }	// end for loop

        // Return the calculated total
        return total;

    } // end computeTotalSnowfall


    // Calculates and returns the average snowfall across all ski resorts
    // Uses computeTotalSnowfall() to calculate the total
    public static double computeAverageSnowfall(double[] snowAmounts) {

        // Return zero if the array contains no snowfall amounts
        if (snowAmounts.length == 0) {
            return 0;
        }	// end if statement

        // Calculate the average by dividing the total by the number of resorts
        double average = computeTotalSnowfall(snowAmounts) / snowAmounts.length;

        // Return the calculated average
        return average;

    } // end computeAverageSnowfall


    // Finds and returns the array index of the resort with the most snowfall
    public static int findResortWithMostSnowfall(double[] snowAmounts) {

        // Return -1 if the array is empty
        if (snowAmounts.length == 0) {
            return -1;
        }	// end if statement

        int index = 0;

        // Compare the remaining snowfall amounts to the current maximum
        for (int i = 1; i < snowAmounts.length; i++) {

            // Check whether the current resort has more snowfall
            if (snowAmounts[i] > snowAmounts[index]) {

                // Update the index when a larger snowfall amount is found
                index = i;
            }	// end if statement

        }	// end for loop

        // Return the index of the resort with the most snowfall
        return index;

    } // end findResortWithMostSnowfall


    // Displays the names and snowfall amounts of resorts above the average
    public static void displayResortsWithAboveAverageSnowfall(
            String[] resorts, double[] snowAmounts, double average) {

        // Check each resort's snowfall amount against the average
        for (int i = 0; i < snowAmounts.length; i++) {

            // Display the resort if its snowfall is greater than the average
            if (snowAmounts[i] > average) {
                System.out.printf("%s gets %.1f inches, which is above average.\n", resorts[i], snowAmounts[i]);
            }	// end if statement

        }	// end for loop

    } // end displayResortsWithAboveAverageSnowfall


    // Makes each dog in the array bark by calling its getName() and getBark() methods
    public static void makeDogsBark(Dog[] dogArray) {

        // Display a heading before listing the dogs
        System.out.println("\nMaking the dogs bark!");
        System.out.println("-----------------------------------------------");

        // Loop through the array and display each dog's name and barking sound
        for (int i = 0; i < dogArray.length; i++) {
            System.out.println(dogArray[i].getName()
                    + " barks like this: " + dogArray[i].getBark());
        }	// end for loop

    } // end makeDogsBark

} // end RobertsJacobAssignment8 class


// Represents a dog with a name and a barking sound
class Dog {

    // Instance variables store the dog's name and barking sound
    private String name;
    private String bark;


    // Constructor initializes a dog's name and barking sound
    public Dog(String name, String bark) {
        this.name = name;
        this.bark = bark;
    }	// end Dog constructor


    // Returns the dog's name
    public String getName() {
        return name;
    }	// end getName


    // Changes the dog's name
    public void setName(String name) {
        this.name = name;
    }	// end setName


    // Returns the dog's barking sound
    public String getBark() {
        return bark;
    }	// end getBark


    // Changes the dog's barking sound
    public void setBark(String bark) {
        this.bark = bark;
    }	// end setBark

} // end Dog class