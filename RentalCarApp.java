package se.fifth.car;

import java.util.ArrayList;
import java.util.Scanner;

public class RentalCarApp {

    ArrayList<RentalCar> rentalCars = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public RentalCarApp() {
        menu();
    }

    void menu() {

        while (true) {
            System.out.println("""
                
                1 Add Vehicle
                2 Add MiniTruck
                3 Exit
                
                """);

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.println("Enter Vehicle fuelConsumption:");
                    String fuel = sc.next();
                    sc.nextLine();

                    System.out.println("Does Vehicle have Sunroof? (true/false):");
                    boolean sunroof = sc.nextBoolean();
                    sc.nextLine();

                    Vehicle v = new Vehicle(true, fuel, sunroof);
                    rentalCars.add(v);
                    System.out.println(v);
                    break;
                }

                case 2 -> {
                    System.out.println("Enter MiniTruck fuelConsumption:");
                    String fuel = sc.next();
                    sc.nextLine();

                    System.out.println("Is Cargo Loader Available? (true/false):");
                    boolean loader = sc.nextBoolean();
                    sc.nextLine();

                    MiniTruck truck = new MiniTruck(true, fuel, loader);
                    rentalCars.add(truck);

                    System.out.println("MiniTruck added successfully");
                    System.out.println("Fuel Consumption = " + truck.getFuelConsumption());

                    System.out.println("Enter Cargo Weight to Load:");
                    double w = sc.nextDouble();
                    sc.nextLine();

                    truck.loadCargo(w);

                    MiniTruck t = new MiniTruck(true, fuel, loader);
                    rentalCars.add(t);
                    System.out.println(t);

                    break;
                }

                case 3 -> {
                    System.out.println("Exit");
                    return;
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}