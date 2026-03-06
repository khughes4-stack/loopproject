package edu.guilford;

import java.util.Scanner;

import javax.sound.midi.SysexMessage;

public class LoopProject {
    public static void main(String[] args) {
        // Example: Counting loop
        // Deposit $1000 in a bank account with 3% annual interest. Add 100$ each
        // year.
        // What is the value of the account at the end of each year for the next 20
        // years?
        double savingsTotal = 1000.0;
        double interestRate = 0.08;
        double annualAddition = 500.0;
        int year = 1;
        int finalYear = 21;

        System.out.printf(" The initial amount is %.2f\n", savingsTotal);

        // Start the loop and have it run while the
        // logical expression year < finalYear is true
        while (year < finalYear) {
            // Beginning of while block
            double addedAmount = savingsTotal * interestRate + annualAddition;
            savingsTotal = savingsTotal + addedAmount;
            System.out.printf(" The total at year %d is %.2f\n", year, savingsTotal);
            // In order to avoid an infinite loop, something in the loop must
            // change values so that the logical expression will become year < finalyear
            // is gauranteed to become false at some iteration
            // In other words, update the value of year before we're out the loop
            year = year + 1;
            // end of the while block--go back to the the logical expression to see if
            // it's still true
        }
        // Sentinal loop
        // Ask the user for a bunch of numbers to add together and stop when the user
        // enters
        // zero and display the total
        Scanner scan = new Scanner(System.in);
        double sentinel = 0;
        double total = 0;
        System.out.println("Enter a value to add to the total (0 to stop)");
        double value = scan.nextDouble();

        // Keep the loop going while (value != 0) evaluates as true
        while (value != 0) {
            total = total + value;
            System.out.print("Enter the next value (0 to stop): ");
            // Make sure to get a new value from the user because it has to become
            // 0 at some iteraiton
            value = scan.nextDouble();
        }
        System.out.printf("The toal is %.2f\n", total);

        // Instantiate a Die object
        Die die1 = new Die(); 
        die1.roll 
    }
}