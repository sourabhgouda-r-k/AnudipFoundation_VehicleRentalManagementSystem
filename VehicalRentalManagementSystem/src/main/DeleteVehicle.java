package main;

import java.util.Scanner;

import dao.VehicleDAO;

public class DeleteVehicle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DELETE VEHICLE =====");

        System.out.print("Enter Vehicle ID to Delete: ");

        int vehicleId = sc.nextInt();

        VehicleDAO dao = new VehicleDAO();

        boolean result =
                dao.deleteVehicle(vehicleId);

        if (result) {

            System.out.println(
                    "Vehicle Deleted Successfully!"
            );

        } else {

            System.out.println(
                    "Failed to Delete Vehicle!"
            );
        }

        sc.close();
    }
}