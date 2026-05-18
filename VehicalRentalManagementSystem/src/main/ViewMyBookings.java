package main;

import java.util.ArrayList;
import java.util.Scanner;

import dao.BookingDAO;
import model.Booking;

public class ViewMyBookings {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "===== VIEW MY BOOKINGS ====="
        );

        System.out.print("Enter User ID: ");

        int userId = sc.nextInt();

        BookingDAO dao = new BookingDAO();

        ArrayList<Booking> bookingList =
                dao.getBookingsByUserId(userId);

        if (bookingList.isEmpty()) {

            System.out.println(
                    "No Bookings Found!"
            );

        } else {

            for (Booking booking : bookingList) {

                System.out.println(
                        "------------------------"
                );

                System.out.println(
                        "Booking ID: " +
                        booking.getBookingId()
                );

                System.out.println(
                        "Vehicle ID: " +
                        booking.getVehicleId()
                );

                System.out.println(
                        "Booking Date: " +
                        booking.getBookingDate()
                );

                System.out.println(
                        "Start Date: " +
                        booking.getStartDate()
                );

                System.out.println(
                        "End Date: " +
                        booking.getEndDate()
                );

                System.out.println(
                        "Total Amount: " +
                        booking.getTotalAmount()
                );

                System.out.println(
                        "Booking Status: " +
                        booking.getBookingStatus()
                );
            }
        }

        sc.close();
    }
}