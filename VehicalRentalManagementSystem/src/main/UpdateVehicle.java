package main;

import java.util.Scanner;

import dao.VehicleDAO;

public class UpdateVehicle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== UPDATE VEHICLE =====");

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = sc.nextInt();

        System.out.print("Enter New Rental Price: ");
        double newPrice = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter New Availability Status: ");
        String newStatus = sc.nextLine();

        VehicleDAO dao = new VehicleDAO();

        boolean result =
                dao.updateVehicle(
                        vehicleId,
                        newPrice,
                        newStatus
                );

        if (result) {

            System.out.println(
                    "Vehicle Updated Successfully!"
            );

        } else {

            System.out.println(
                    "Failed to Update Vehicle!"
            );
        }

        sc.close();
    }
}