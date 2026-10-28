package com.pluralsight;
import java.util.Scanner;

public class vehicleApplication {
    // creating the shared variables  so every method can u use them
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

        // While it is true, the menu keeps showing
        // choosing 6 will quit it
        boolean running = true;

        // Repeat while "running" is true: show the menu, read a choice, do it.
        while (running) {
            System.out.println("What do you want to do?");
            System.out.println(" 1 - List all vehicles");
            System.out.println(" 2 - Search by make/model");
            System.out.println(" 3 - Search by price range");
            System.out.println(" 4 - Search by color");
            System.out.println(" 5 - Add a vehicle");
            System.out.println(" 6 - Quit");
            System.out.println("Enter your command: ");

            int command = scanner.nextInt();   // read the number the user typed
            scanner.nextLine();// throw away the leftover Enter key
            // adding switch cases
            switch (command) {
                case 1:
                    listAllVehicles();
                    break;
                case 2:
                    findVehiclesByMakeModel();
                    break;
                case 3:
                    findVehiclesByPrice();
                    break;
                case 4:
                    findVehiclesByColor();
                    break;
                case 5:
                    addAVehicle();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    running = false;   // the loop stops when it checks "running" again
                    break;
                default:
                    // Any number that isn't 1-6 ends up here.
                    System.out.println("Please enter a number from 1 to 6.");
                    break;
            }


        }
    }

    //print cars
    static void printVehicle(Vehicle v) {
        System.out.println(v.getVehicleId() + " | " + v.getMakeModel() + " | " + v.getColor()
                + " | " + v.getOdometerReading() + " miles | $" + v.getPrice());
    }

    //option case1
    static void listAllVehicles() {
        // Go through each filled spot. We stop at "count", not 20,

        for (int i = 0; i < count; i++) {
            printVehicle(vehicles[i]);
        }
    }

    //option case2
    static void findVehiclesByMakeModel() {
        System.out.println("Enter make/model: ");
        String search = scanner.nextLine();   // read the whole line, spaces included

        // Check every car; print it only if its name matches.

        for (int i = 0; i < count; i++) {
            if (vehicles[i].getMakeModel().equalsIgnoreCase(search)) {
                printVehicle(vehicles[i]);
            }
        }
    }

    //option case 3
    static void findVehiclesByPrice() {
        System.out.println("Enter minimum price: ");
        double min = scanner.nextDouble();
        System.out.println("Enter maximum price: ");
        double max = scanner.nextDouble();
        scanner.nextLine();   // throw away the leftover Enter key

        // Print cars whose price is between min and max.
        // "&&" means BOTH conditions must be true.
        for (int i = 0; i < count; i++) {
            if (vehicles[i].getPrice() >= min && vehicles[i].getPrice() <= max) {
                printVehicle(vehicles[i]);
            }
        }
    }

    //option case 4
    static void findVehiclesByColor() {
        System.out.println("Enter color: ");
        String color = scanner.nextLine();

        // Same idea as the make/model search, but checking the color.
        for (int i = 0; i < count; i++) {
            if (vehicles[i].getColor().equalsIgnoreCase(color)) {
                printVehicle(vehicles[i]);
            }


        }
    }

    static void addAVehicle() {
        // Stop if the lot is full, so we don't go past spot 19 and crash.
        if (count == vehicles.length) {
            System.out.println("Sorry, the inventory is full.");
            return;
        }

        // Ask for each piece of information.
        System.out.println("Enter vehicle ID: ");
        long id = scanner.nextLong();
        scanner.nextLine();   // clear the Enter key before reading text

        System.out.println("Enter make/model: ");
        String makeModel = scanner.nextLine();

        System.out.println("Enter color: ");
        String color = scanner.nextLine();

        System.out.println("Enter odometer reading: ");
        int odometer = scanner.nextInt();

        System.out.println("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();   // clear the Enter key before the menu reads again

        // Build the new car and park it in the next empty spot.
        // With 6 cars, count is 6, so the new car goes into spot 6 (the 7th car).
        vehicles[count] = new Vehicle(id, makeModel, color, odometer, price);

        // One more car now, so the next new car goes in the following spot.
        count++;


    }


}