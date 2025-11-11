package com.week4;

public class arrayloop4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Question2
    //Create an array of names
    String[] names = {"Alice", "Bob", "Catherine", "Daniel"};
    // Calculate the average number of letters per name
    int totalLetters = 0;
    for (String name : names) {
        totalLetters += name.length();
    }
    double averageLetters = (double) totalLetters / names.length;
    System.out.println("Average number of letters per name: " + averageLetters);

    //Concatenate all names together, separated by spaces
    StringBuilder concatenatedNames = new StringBuilder();
    for (String name : names) {
        concatenatedNames.append(name).append(" ");
    }
    System.out.println("Concatenated names: " + concatenatedNames.toString().trim());
	//Question 3 and 4 you can access the first and last elements by using their indices; 
	//for the first element by using int firstElement = array[0];
	//for the last element by using int lastElement = array[array.length - 1];
    
	//Question5 
    //Create a new array of int called nameLengths
	int[] nameLengths = new int[names.length];

    //Question6
    //Write a loop to iterate over the names array and populate nameLengths
    for (int i = 0; i < names.length; i++) {
        nameLengths[i] = names[i].length();
    }

    //Write a loop to calculate the sum of all elements in nameLengths
    int sum = 0;
    for (int length : nameLengths) {
        sum += length;
    }

    //Print the result to the console
    System.out.println("The sum of all name lengths is: " + sum);
}
}
