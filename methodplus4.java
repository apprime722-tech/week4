package com.week4;

public class methodplus4 {
	public static void main(String[] args) {
	}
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
}