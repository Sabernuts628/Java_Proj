package org.example;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.print("Enter a year: ");// this line is a simple print so the user can enter the year
        int year = s.nextInt();// int year as a scanner to receive input from user

        int leapyear = year % 4; //the input is then calculated along with a formula to determine if its a leapyear




        if (leapyear == 0 || leapyear == 400) {     // This statement uses if else condition to determine whether it is a leap year or not
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
        System.out.println(leapyear);  // this was used to test the results of the calculations
    }
}