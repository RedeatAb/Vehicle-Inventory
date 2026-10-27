package com.pluralsight;
import java.util.Scanner;

public class vehicleApplication {
    // creating the static  so that we can use it through the program
     static Vehicle[] vehicles = new Vehicle[20];
     static int count = 0;
     static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //preloading the inventory
        vehicles[0] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500);
        vehicles[1] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000);
        vehicles[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        vehicles[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        vehicles[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        vehicles[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);
        count = 6;
    }
}
