/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject7;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Mavenproject7 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
    // Ask user to enter
    double CurrentAirtimeBalance;
    double PriceOfDataBundle;
    
    System.out.print("Enter Current Account Balance: " + "R");
    CurrentAirtimeBalance = input.nextDouble();
    
    System.out.print("Enter Price of data bundle: " + "R");
    PriceOfDataBundle = input.nextDouble();
    
    String Result;
    String Display;
    
    if (CurrentAirtimeBalance <= 0) {
        Result = "Invalid Balance";
    } else {
        Result = "Purchase Successful";
    }
    
    double RemainingBalance = (CurrentAirtimeBalance - PriceOfDataBundle);
    
    if (CurrentAirtimeBalance < PriceOfDataBundle) {
        Display = "Insufficient Funds";
    } else {
        Display = "Purchase Successful";
    }
    
    if (RemainingBalance >= 50) {
        Display = "You qualify for a bonus offer";
    } else {
        Display = "No Bonus";
    }
    
    // Display the following
    System.out.println("\n------ Transaction details ------");
    System.out.println("Current Airtime balance: " + "R" + CurrentAirtimeBalance);
    System.out.println("Price of data bundle: " + "R" + PriceOfDataBundle);
    System.out.println("Result: " + Result);
    System.out.println("Display: " + Display);
    System.out.println("Remaining Balance: " + "R" + RemainingBalance);
    
    input.close();
    }
}

    
