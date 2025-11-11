package com.week4;

public class Week4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Question1
		//Create the array and calculate the difference
        int[] ages = {3, 9, 23, 64, 2, 8, 28, 93};
        int difference = ages[ages.length - 1] - ages[0]; // Last element - First element
        System.out.println("Difference between last and first element: " + difference);
        
        //Create a new array with 9 elements
        int[] ages2 = {25, 30, 35, 40, 45, 50, 55, 60, 65};

        //Subtract the first element from the last element programmatically
        	int difference1 = ages2[ages2.length - 1] - ages2[0];
        
        System.out.println("Difference between last and first element: " + difference1);

        //Demonstrate dynamic indexing for arrays of different lengths
        System.out.println("First element: " + ages2[0]);
        System.out.println("Last element: " + ages2[ages2.length - 1]);

        //Use a loop to calculate the average age
        int sum = 0;
        for (int age : ages2) {
            sum += age;
        }
        double average = (double) sum / ages2.length;
        System.out.println("Average age: " + average);
        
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
        sum = 0;
        for (int length : nameLengths) {
            sum += length;
        }

        //Print the result to the console
        System.out.println("The sum of all name lengths is: " + sum);
        
        // Test repeatWord
	    System.out.println(repeatWord("Hello", 3)); // Output: HelloHelloHello

	    // Test getFullName
	    System.out.println(getFullName("John", "Doe")); // Output: John Doe

	    // Test isSumGreaterThan100
	    int[] intArray = {50, 30, 25};
	    System.out.println(isSumGreaterThan100(intArray)); // Output: true

	    // Test calculateAverage
	    double[] doubleArray = {10.5, 20.5, 30.0};
	    System.out.println(calculateAverage(doubleArray)); // Output: 20.333333333333332   
	    
	    // Test Average of Two Arrays of Doubles
	    double[] doubleArray2 = {10.6, 20.5, 30.0};
	    System.out.println(isFirstAverageGreater(doubleArray, doubleArray2));
	    
	    // Test Will Buy a Drink
	    boolean willBuyDrink = true;
	    double mIP = 10.5;
	    System.out.println(willBuyDrink(willBuyDrink, mIP));
	    
	    // Test Own Method
	    String title = "Dr.";
        String firstName = "Jane";
        String middleName = "M.";
        String lastName = "Doe";

        String fullName = createFullName(title, firstName, middleName, lastName);
        System.out.println("Full Name: " + fullName);
} //end of main
	
	
		//Question7
				//Concatenate a word to itself n times
				public static String repeatWord(String word, int n) {
				    StringBuilder result = new StringBuilder();
				    for (int i = 0; i < n; i++) {
				        result.append(word);
				    }
				    return result.toString();
				}

				//Question8
				//Combine first name and last name into a full name
				public static String getFullName(String firstName, String lastName) {
				    return firstName + " " + lastName;
				}

				//Question9
				//Check if the sum of an array is greater than 100
				public static boolean isSumGreaterThan100(int[] numbers) {
				    int sum = 0;
				    for (int num : numbers) {
				        sum += num;
				    }
				    return sum > 100;
				//Question10
				//Calculate average of an array of doubles
		}
				public static double calculateAverage(double[] array) {
		    if (array == null || array.length == 0) {
		        throw new IllegalArgumentException("Array must not be null or empty.");
		    }
		    double sum = 0;
		    for (double num : array) {
		        sum += num;
		    }
		    return sum / array.length;
		}
				//Question11
				//Compare averages of two arrays of doubles
		public static boolean isFirstAverageGreater(double[] array1, double[] array2) {
		    if ((array1 == null || array1.length == 0) || (array2 == null || array2.length == 0)) {
		        throw new IllegalArgumentException("Both arrays must not be null or empty.");
		    }
		    double avg1 = calculateAverage(array1);
		    double avg2 = calculateAverage(array2);
		    return avg1 > avg2;
		}
				//Question12
				//Decide whether to buy a drink
		public static boolean willBuyDrink(boolean isHotOutside, double moneyInPocket) {
		    return isHotOutside && moneyInPocket > 10.50;
		}
		    //Own Method
		    public static String createFullName(String title, String firstName, String middleName, String lastName) {
		        return title + " " + firstName + " " + middleName + " " + lastName;
		    }
		    
		   
} //end of class