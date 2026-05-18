package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Booking;
import util.DBConnection;

public class BookingDAO {

    // BOOK VEHICLE
    public boolean bookVehicle(Booking booking) {

        String query =
                "INSERT INTO bookings(user_id, vehicle_id, booking_date, start_date, end_date, total_amount, booking_status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, booking.getUserId());
            pst.setInt(2, booking.getVehicleId());
            pst.setString(3, booking.getBookingDate());
            pst.setString(4, booking.getStartDate());
            pst.setString(5, booking.getEndDate());
            pst.setDouble(6, booking.getTotalAmount());
            pst.setString(7, booking.getBookingStatus());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // VIEW BOOKINGS BY USER ID
    public ArrayList<Booking> getBookingsByUserId(
            int userId) {

        ArrayList<Booking> bookingList =
                new ArrayList<>();

        String query =
                "SELECT * FROM bookings WHERE user_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Booking booking = new Booking();

                booking.setBookingId(
                        rs.getInt("booking_id")
                );

                booking.setUserId(
                        rs.getInt("user_id")
                );

                booking.setVehicleId(
                        rs.getInt("vehicle_id")
                );

                booking.setBookingDate(
                        rs.getString("booking_date")
                );

                booking.setStartDate(
                        rs.getString("start_date")
                );

                booking.setEndDate(
                        rs.getString("end_date")
                );

                booking.setTotalAmount(
                        rs.getDouble("total_amount")
                );

                booking.setBookingStatus(
                        rs.getString("booking_status")
                );

                bookingList.add(booking);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return bookingList;
    }

    // CANCEL BOOKING
    public boolean cancelBooking(int bookingId) {

        String query =
                "UPDATE bookings SET booking_status = 'Cancelled' WHERE booking_id = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, bookingId);

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}