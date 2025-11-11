package com.week4;

public class ownmethod4 { //method creates full name with title
    public static String createFullName(String title, String firstName, String middleName, String lastName) {
        return title + " " + firstName + " " + middleName + " " + lastName;
    }

    public static void main(String[] args) {
        String title = "Dr.";
        String firstName = "Jane";
        String middleName = "M.";
        String lastName = "Doe";

        String fullName = createFullName(title, firstName, middleName, lastName);
        System.out.println("Full Name: " + fullName);
    }
}