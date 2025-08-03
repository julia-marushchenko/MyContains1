// Java program to check if text contains phrase or word

package com.contains;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating string to check if there is a phrase
        String str = "New string is created";

        // Contains "new" or nor
        System.out.println("Contains \"new\" or nor: " + str.contains("new"));

        // Contains "New" or nor
        System.out.println("Contains \"New\" or nor: " + str.contains("New"));

        // Contains "String" or nor
        System.out.println("Contains \"String\" or nor: " + str.contains("String"));

        // Contains "string" or nor
        System.out.println("Contains \"string\" or nor: " + str.contains("string"));

        // Contains "string" or nor with contentEquals() method
        System.out.println("Contains \"string\" or nor: " + str.contentEquals("string"));

        // Contains "New string is created" or nor with contentEquals() method
        System.out.println("Contains \"New string is created\" or nor: " +
                str.contentEquals("New string is created"));
    }
}