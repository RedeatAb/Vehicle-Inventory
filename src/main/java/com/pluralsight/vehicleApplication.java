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
            switch (command) {
                case 1:
                    listAllVehicles();
                    break;
            }


        }
    }
    //print cars
    static void printVehicle(Vehicle v) {
        System.out.println(v.getVehicleId() + " | " + v.getMakeModel() + " | " + v.getColor()
                + " | " + v.getOdometerReading() + " miles | $" + v.getPrice());
    }

    static void listAllVehicles() {
        // Go through each filled spot. We stop at "count", not 20,
        // so we never touch the empty spots (which would crash the program).
        for (int i = 0; i < count; i++) {
            printVehicle(vehicles[i]);
        }
    }
}
