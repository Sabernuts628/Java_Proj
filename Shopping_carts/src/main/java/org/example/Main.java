package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] codes = {"A9X2L7", "M3Q5Z8", "TKK1R4", "B6N9E2", "J4W8C3", "P2D6V5",};
        String[] items = {"Rice", "Beef", "Pork", "Oats", "Eggs", "Milk",};
        Double[] prices = {229.99, 75.20, 120.99, 340.43, 120.00, 250.50};
        double totalprice = 0;

        while (true) {
            System.out.println("\n");
            System.out.println("Welcome to GuMart Shopping Market");
            System.out.println("[A]dd item");
            System.out.println("[R]emove item");
            System.out.println("[D]isplay cart");
            System.out.println("[C]heckout");
            System.out.println("[E]xit");
            System.out.print("Pick an option: ");
            String opt = s.nextLine();
            System.out.println("\n");

            if (opt.equalsIgnoreCase("A")) {
                System.out.print("Enter Item Code: ");
                String pickitem = s.nextLine().trim();

                for (int i = 0; i < codes.length; i++) {
                    if (pickitem.equalsIgnoreCase(codes[i])) {
                        System.out.println("The item " + items[i] + " with the price of " + prices[i]);
                        totalprice += prices[i];
                    }
                }


            } else if (opt.equalsIgnoreCase("D")) {
                for (int i = 0; i < items.length; i++) {
                    System.out.println(items[i] + "\t\t" + codes[i] + "\t\t" + prices[i] + "\n");

                }

            } else if (opt.equalsIgnoreCase("c")) {

                System.out.println("Total price is: " + totalprice);

            } else if (opt.equalsIgnoreCase("E")) {
                break;
            } else if (opt.equalsIgnoreCase("R")) {
                System.out.print("Code item to remove from cart: ");
                String removeitem = s.nextLine().trim();

                for (int i = 0; i < codes.length; i++) {
                    if (removeitem.equalsIgnoreCase(codes[i])) {
                        System.out.println("The item " + items[i] + " with the price of " + prices[i]);
                        System.out.println("Has been removed from the cart");
                        totalprice -= prices[i];
                    }
                }
            }
        }
    }
}