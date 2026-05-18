package main;

import java.time.LocalDate;
import java.util.Scanner;

import dao.BookingDAO;
import dao.VehicleDAO;
import model.Booking;

public class BookVehicle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== BOOK VEHICLE =====");

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();

        System.out.print("Enter Vehicle ID: ");
        int vehicleId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Start Date (YYYY-MM-DD): ");
        String startDate = sc.nextLine();

        System.out.print("Enter End Date (YYYY-MM-DD): ");
        String endDate = sc.nextLine();

        System.out.print("Enter Total Amount: ");
        double totalAmount = sc.nextDouble();

        String bookingDate =
                LocalDate.now().toString();

        String bookingStatus = "Booked";

        Booking booking = new Booking(
                userId,
                vehicleId,
                bookingDate,
                startDate,
                endDate,
                totalAmount,
                bookingStatus
        );

        BookingDAO bookingDAO = new BookingDAO();

        boolean result =
                bookingDAO.bookVehicle(booking);

        if (result) {

            // Update Vehicle Status
            VehicleDAO vehicleDAO =
                    new VehicleDAO();

            vehicleDAO.updateVehicle(
                    vehicleId,
                    totalAmount,
                    "Rented"
            );

            System.out.println(
                    "Vehicle Booked Successfully!"
            );

        } else {

            System.out.println(
                    "Booking Failed!"
            );
        }

        sc.close();
    }
}