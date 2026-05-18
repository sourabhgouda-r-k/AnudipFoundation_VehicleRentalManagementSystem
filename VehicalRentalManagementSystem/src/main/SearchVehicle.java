package main;

import java.util.Scanner;

import dao.VehicleDAO;
import model.Vehicle;

public class SearchVehicle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SEARCH VEHICLE =====");

        System.out.print("Enter Vehicle ID: ");

        int vehicleId = sc.nextInt();

        VehicleDAO dao = new VehicleDAO();

        Vehicle vehicle =
                dao.searchVehicleById(vehicleId);

        if (vehicle != null) {

            System.out.println("Vehicle Found!");

            System.out.println("----------------------");

            System.out.println(
                    "Vehicle ID: " +
                    vehicle.getVehicleId()
            );

            System.out.println(
                    "Vehicle Name: " +
                    vehicle.getVehicleName()
            );

            System.out.println(
                    "Brand: " +
                    vehicle.getBrand()
            );

            System.out.println(
                    "Model: " +
                    vehicle.getModel()
            );

            System.out.println(
                    "Type: " +
                    vehicle.getVehicleType()
            );

            System.out.println(
                    "Price Per Day: " +
                    vehicle.getRentalPricePerDay()
            );

            System.out.println(
                    "Status: " +
                    vehicle.getAvailabilityStatus()
            );

            System.out.println(
                    "Fuel Type: " +
                    vehicle.getFuelType()
            );

            System.out.println(
                    "Registration Number: " +
                    vehicle.getRegistrationNumber()
            );

        } else {

            System.out.println("Vehicle Not Found!");
        }

        sc.close();
    }
}