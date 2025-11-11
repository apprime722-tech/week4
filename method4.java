package com.week4;

public class method4 {
	// 1. Method to concatenate a word to itself n times
	public static String repeatWord(String word, int n) {
	    StringBuilder result = new StringBuilder();
	    for (int i = 0; i < n; i++) {
	        result.append(word);
	    }
	    return result.toString();
	}

	// 2. Method to return a full name from first and last name
	public static String getFullName(String firstName, String lastName) {
	    return firstName + " " + lastName;
	}

	// 3. Method to check if the sum of an int array is greater than 100
	public static boolean isSumGreaterThan100(int[] numbers) {
	    int sum = 0;
	    for (int num : numbers) {
	        sum += num;
	    }
	    return sum > 100;
	}

	// 4. Method to calculate the average of a double array
	public static double calculateAverage(double[] numbers) {
	    double sum = 0;
	    for (double num : numbers) {
	        sum += num;
	    }
	    return sum / numbers.length;
	}
	public static void main(String[] args) {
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
	}
}