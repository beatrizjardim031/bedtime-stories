package com.pluralsight;

import java.util.Scanner;
import java.io.*;

public class Program {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        //asks the user for the filename and stores it in "usersChoice"
        System.out.println("Type in the name of the story you want to read and add .txt in the end: ");
        String userChoice = input.nextLine();
        int lineNumber = 1; // will check which line the user is on

        //try to run this risky code
        try {
            FileReader fileReader = new FileReader(userChoice); // opens the file the user asked for
            BufferedReader bufferedReader = new BufferedReader(fileReader);// creates the reader that will go through line by line

            String line = bufferedReader.readLine(); // reads the first line of the file

            while (line != null){ // keep reading as long as there are still lines to read (until is null)
                System.out.printf("%d. %s%n", lineNumber, line);
                line = bufferedReader.readLine(); // moves forward in the file (reads the next line)
                lineNumber++; // adds 1 to the counter so the next l;ine gets the next number
            }
            bufferedReader.close();// closes the file
        } catch (IOException e) { // if anything goes wrong print this message instead of crashing
            System.out.println("Oop, I don't know this story... Bye");
        }

    }
}
