package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Payment;
import util.DBConnection;

public class PaymentDAO {

    // MAKE PAYMENT
    public boolean makePayment(Payment payment) {

        String query =
                "INSERT INTO payments(booking_id, amount, payment_date, payment_method, payment_status) VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, payment.getBookingId());

            pst.setDouble(2, payment.getAmount());

            pst.setString(3, payment.getPaymentDate());

            pst.setString(4, payment.getPaymentMethod());

            pst.setString(5, payment.getPaymentStatus());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    // VIEW ALL PAYMENTS
    public ArrayList<Payment> getAllPayments() {

        ArrayList<Payment> paymentList =
                new ArrayList<>();

        String query = "SELECT * FROM payments";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement pst =
                    con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Payment payment = new Payment();

                payment.setPaymentId(
                        rs.getInt("payment_id")
                );

                payment.setBookingId(
                        rs.getInt("booking_id")
                );

                payment.setAmount(
                        rs.getDouble("amount")
                );

                payment.setPaymentDate(
                        rs.getString("payment_date")
                );

                payment.setPaymentMethod(
                        rs.getString("payment_method")
                );

                payment.setPaymentStatus(
                        rs.getString("payment_status")
                );

                paymentList.add(payment);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return paymentList;
    }
}