package main;

import java.util.Scanner;

import dao.VehicleDAO;
import model.Vehicle;

public class AddVehicle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ADD VEHICLE =====");

        System.out.print("Enter Vehicle Name: ");
        String vehicleName = sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String vehicleType = sc.nextLine();

        System.out.print("Enter Rental Price Per Day: ");
        double rentalPrice = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Availability Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Fuel Type: ");
        String fuelType = sc.nextLine();

        System.out.print("Enter Registration Number: ");
        String regNumber = sc.nextLine();

        // Create Vehicle Object
        Vehicle vehicle = new Vehicle(
                vehicleName,
                brand,
                model,
                vehicleType,
                rentalPrice,
                status,
                fuelType,
                regNumber
        );

        // DAO Object
        VehicleDAO dao = new VehicleDAO();

        boolean result = dao.addVehicle(vehicle);

        if (result) {

            System.out.println("Vehicle Added Successfully!");

        } else {

            System.out.println("Failed to Add Vehicle!");

        }

        sc.close();
    }
}