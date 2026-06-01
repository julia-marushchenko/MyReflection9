/**
 *  Java program to demonstrate reflection.
 */

package com.myreflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/**
 *  Main class.
 */
public class Main {

    // Fields of the class Main.
    public int i;
    public String str = "Java";
    private double j;

    // Default constructor.
    public Main() {

        // Printing to the console.
        System.out.println("Hello 0.");

    }

    // Constructor.
    public Main(int i) {

        // Printing to the console.
        System.out.println("Hello 1.");

    }

    // Constructor.
    public Main(int i, int j) {

        // Printing to the console.
        System.out.println("Hello 2.");

    }

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an instance of a class Main.
        Main main = new Main();

        // Getting all fields of the class Main.
        Field[] allFields = main.getClass().getDeclaredFields();

        System.out.println("All fields include private, protected, and default: ");

        // Printing all the fields of class Main to console.
        for (Field element : allFields) {
            System.out.println("The field is " + element.getName());
        }

        // Getting values particular field and printing its value to the console.
        try {
            Field f =  main.getClass().getField("str");
            System.out.println("The field is str " + f.get(main)); // Output: Java

            // Setting new value to a field str.
            f.set(main, "Java cool.");

            // Printing value of field str to console.
            System.out.println("New value of str is " + main.str);

        } catch (Exception ex) {

            ex.printStackTrace();

        }

    }
}