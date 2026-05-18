package main;

import java.util.ArrayList;

import dao.VehicleDAO;
import model.Vehicle;

public class ViewVehicles {

    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();

        ArrayList<Vehicle> vehicleList =
                dao.getAllVehicles();

        System.out.println("===== ALL VEHICLES =====");

        for (Vehicle vehicle : vehicleList) {

            System.out.println("----------------------------");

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
        }
    }
}