public class ForestTrees {

    public static void main(String[] args) {
        /*
         * Name: Jacob Roberts
         * Class: CS1150 (T/Thu)
         * Due: Nov. 19, 2026
         * Description: Assignment #10
         * Work with Tree objects in an array in main and in a Forest object.
         */
    		// Creating an array of Tree objects (7 trees)
        Tree[] trees = new Tree[7];
        trees[0] = new Tree("Giant Sequoia", 275);
        trees[1] = new Tree("Fremont Cottonwood", 68);
        trees[2] = new Tree("Sitka Spruce", 330);
        trees[3] = new Tree("Coast Douglas Fir", 297);
        trees[4] = new Tree("Costal Redwood", 379);
        trees[5] = new Tree("Southern Magnolia", 87);
        trees[6] = new Tree("White Oak", 144);

        // Part 1: Work directly with the array in main.
        // formatting the output as outlined in the assignment instructions
        System.out.println("********************************************");
        System.out.println("Trees In Array");
        System.out.println("********************************************");
        System.out.println("--------------------------------------------");
        System.out.printf("%-30s %s%n", "Tree", "Height");
        System.out.println("--------------------------------------------");
        
        // Iterate through the array of trees and print out the type and height of each tree
        for (int i = 0; i < trees.length; i++) {
            System.out.printf("%-30s %d%n", trees[i].getType(),
                    trees[i].getHeight());
        }	// end of for loop

        Tree tallestTree = trees[0];
        for (int i = 1; i < trees.length; i++) {
            if (trees[i].getHeight() > tallestTree.getHeight()) {
                tallestTree = trees[i];
            }	// end of if statement
        }	// end of for loop
        
        // Print out the tallest tree in the array
        System.out.println("--------------------------------------------");
        System.out.println("Tallest tree in the array of trees");
        System.out.println("--------------------------------------------");
        System.out.println("Tree: " + tallestTree.getType());
        System.out.println("Height: " + tallestTree.getHeight() + " feet");
        System.out.println();

        // Part 2: Access the Forest's private array through public methods.
        // Create a Forest object and add the trees to it
        Forest forest = new Forest("Redwood National Forest", 200);
        for (int i = 0; i < trees.length; i++) {
            forest.addTree(trees[i]);
        }
        
        	// formatting the output as outlined in the assignment instructions
        System.out.println("********************************************");
        System.out.println("Trees In Forest Object");
        System.out.println("********************************************");
        System.out.println("--------------------------------------------");
        System.out.printf("%-30s %s%n", "Tree", "Height");
        System.out.println("--------------------------------------------");
        
        	// Calling displayTrees() method to print out the type of each tree in the forest
        forest.displayTrees();
        
        	// Calling findTallestTree() method to find the tallest tree in the forest
        Tree tallestForestTree = forest.findTallestTree();
        System.out.println("--------------------------------------------");
        System.out.println("Tallest tree in forest");
        System.out.println("--------------------------------------------");
        System.out.println("Forest: " + forest.getName());
        
        // Check if the tallest tree is not null before printing its details, since I make it evaluate to null by default.
        if (tallestForestTree != null) {
            System.out.println("Tree: " + tallestForestTree.getType());
            System.out.println("Height: " + tallestForestTree.getHeight() + " feet");
        }
        // end of if statement 
        else {
            System.out.println("The forest has no trees.");
        }	// end of else statement
        
    }	// end of main method
    
}	// end of Assignment10 class

class Tree {
    private String type;
    private int height;
    	// Constructor for the Tree class that initializes the type and height of the tree.
    
    public Tree(String type, int height) {
        this.type = type;
        this.height = height;
    }	// end of constructor "Tree"
    
    	// Getter method for the type of the tree
    public String getType() {
        return type;
    }	// end of getType method
    
    	// Getter method for the height of the tree
    public int getHeight() {
        return height;
    }	// end of getHeight method
}	// end of Tree class



class Forest {
    private String name;
    private Tree[] trees;
    private int currentNumTrees;
    	/* Constructor for the Forest class that initializes the name of the forest, creates an array of Tree objects with a 
    	*specified maximum number of trees, and sets the current number of trees to 0.
    	*/
    
    public Forest(String name, int maxNumTrees) {
        this.name = name;
        trees = new Tree[maxNumTrees];
        currentNumTrees = 0;
    }	// end of constructor "Forest"

    public String getName() {
        return name;
    }	// end of getName method

    public void addTree(Tree treeToAdd) {
    	// Check if the current number of trees is less than the maximum capacity of the forest before adding a new tree
        if (currentNumTrees < trees.length) {
            trees[currentNumTrees] = treeToAdd;
            currentNumTrees++;
        }	// end of if statement 
        
        else {
            System.out.println("Cannot add more trees. The forest is full.");
        }	// end of else statement
        
    }	// end of addTree method

    public Tree findTallestTree() {
    	// Check if there are any trees in the forest before finding the tallest tree
        if (currentNumTrees == 0) {
            return null;
        }	// end of if statement

        Tree tallestTree = trees[0];
        
        // Iterate through the array of trees to find the tallest tree
        for (int i = 1; i < currentNumTrees; i++) {
            if (trees[i].getHeight() > tallestTree.getHeight()) {
                tallestTree = trees[i];
            }	// end of if statement
            
        }	// end of for loop
        return tallestTree;
        
    }	// end of findTallestTree method

    public void displayTrees() {
        for (int i = 0; i < currentNumTrees; i++) {
            System.out.printf("%-30s %d%n", trees[i].getType(),
                    trees[i].getHeight());
        }	// end of for loop
        
    }	// end of displayTrees method
    
}	// end of Forest class