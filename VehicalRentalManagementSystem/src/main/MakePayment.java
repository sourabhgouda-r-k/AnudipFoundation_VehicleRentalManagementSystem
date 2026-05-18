package main;

import java.time.LocalDate;
import java.util.Scanner;

import dao.PaymentDAO;
import model.Payment;

public class MakePayment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "===== MAKE PAYMENT ====="
        );

        System.out.print("Enter Booking ID: ");
        int bookingId = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        sc.nextLine();

        System.out.print(
                "Enter Payment Method (Cash/UPI/Card): "
        );

        String paymentMethod = sc.nextLine();

        String paymentDate =
                LocalDate.now().toString();

        String paymentStatus = "Paid";

        Payment payment = new Payment(
                bookingId,
                amount,
                paymentDate,
                paymentMethod,
                paymentStatus
        );

        PaymentDAO dao = new PaymentDAO();

        boolean result =
                dao.makePayment(payment);

        if (result) {

            System.out.println(
                    "Payment Successful!"
            );

        } else {

            System.out.println(
                    "Payment Failed!"
            );
        }

        sc.close();
    }
}