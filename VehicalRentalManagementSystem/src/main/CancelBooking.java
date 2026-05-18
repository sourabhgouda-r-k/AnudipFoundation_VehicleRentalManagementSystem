package main;

import java.util.Scanner;

import dao.BookingDAO;
import dao.VehicleDAO;

public class CancelBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "===== CANCEL BOOKING ====="
        );

        System.out.print("Enter Booking ID: ");

        int bookingId = sc.nextInt();

        System.out.print("Enter Vehicle ID: ");

        int vehicleId = sc.nextInt();

        BookingDAO bookingDAO =
                new BookingDAO();

        boolean result =
                bookingDAO.cancelBooking(
                        bookingId
                );

        if (result) {

            VehicleDAO vehicleDAO =
                    new VehicleDAO();

            vehicleDAO.updateVehicleStatus(
                    vehicleId,
                    "Available"
            );

            System.out.println(
                    "Booking Cancelled Successfully!"
            );

        } else {

            System.out.println(
                    "Failed to Cancel Booking!"
            );
        }

        sc.close();
    }
}