package main;

import java.util.ArrayList;

import dao.PaymentDAO;
import model.Payment;

public class ViewPayments {

    public static void main(String[] args) {

        PaymentDAO dao = new PaymentDAO();

        ArrayList<Payment> paymentList =
                dao.getAllPayments();

        System.out.println(
                "===== PAYMENT HISTORY ====="
        );

        for (Payment payment : paymentList) {

            System.out.println(
                    "--------------------------"
            );

            System.out.println(
                    "Payment ID: " +
                    payment.getPaymentId()
            );

            System.out.println(
                    "Booking ID: " +
                    payment.getBookingId()
            );

            System.out.println(
                    "Amount: " +
                    payment.getAmount()
            );

            System.out.println(
                    "Payment Date: " +
                    payment.getPaymentDate()
            );

            System.out.println(
                    "Payment Method: " +
                    payment.getPaymentMethod()
            );

            System.out.println(
                    "Payment Status: " +
                    payment.getPaymentStatus()
            );
        }
    }
}