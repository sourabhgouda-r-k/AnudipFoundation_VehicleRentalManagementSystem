package main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import dao.BookingDAO;
import dao.PaymentDAO;
import dao.UserDAO;
import dao.VehicleDAO;

import model.Booking;
import model.Payment;
import model.User;
import model.Vehicle;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();

        VehicleDAO vehicleDAO = new VehicleDAO();

        BookingDAO bookingDAO = new BookingDAO();

        PaymentDAO paymentDAO = new PaymentDAO();

        while (true) {

            System.out.println("\n===== VEHICLE RENTAL SYSTEM =====");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // REGISTER
                case 1:

                    System.out.println("\n===== REGISTER =====");

                    System.out.print("Full Name: ");
                    String fullName = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    User newUser = new User(
                            fullName,
                            email,
                            password,
                            phone,
                            address
                    );

                    boolean registerResult =
                            userDAO.registerUser(newUser);

                    if (registerResult) {

                        System.out.println(
                                "Registration Successful!"
                        );

                    } else {

                        System.out.println(
                                "Registration Failed!"
                        );
                    }

                    break;

                // LOGIN
                case 2:

                    System.out.println("\n===== LOGIN =====");

                    System.out.print("Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Password: ");
                    String loginPassword = sc.nextLine();

                    // ADMIN LOGIN
                    if (loginEmail.equals("admin")
                            && loginPassword.equals("admin123")) {

                        while (true) {

                            System.out.println(
                                    "\n===== ADMIN MENU ====="
                            );

                            System.out.println(
                                    "1. Add Vehicle"
                            );

                            System.out.println(
                                    "2. View Vehicles"
                            );

                            System.out.println(
                                    "3. Update Vehicle"
                            );

                            System.out.println(
                                    "4. Delete Vehicle"
                            );

                            System.out.println(
                                    "5. View Payments"
                            );

                            System.out.println(
                                    "6. Logout"
                            );

                            System.out.print(
                                    "Enter Choice: "
                            );

                            int adminChoice =
                                    sc.nextInt();

                            sc.nextLine();

                            switch (adminChoice) {

                                // ADD VEHICLE
                                case 1:

                                    System.out.println(
                                            "\n===== ADD VEHICLE ====="
                                    );

                                    System.out.print(
                                            "Vehicle Name: "
                                    );

                                    String vehicleName =
                                            sc.nextLine();

                                    System.out.print(
                                            "Brand: "
                                    );

                                    String brand =
                                            sc.nextLine();

                                    System.out.print(
                                            "Model: "
                                    );

                                    String model =
                                            sc.nextLine();

                                    System.out.print(
                                            "Vehicle Type: "
                                    );

                                    String vehicleType =
                                            sc.nextLine();

                                    System.out.print(
                                            "Rental Price Per Day: "
                                    );

                                    double rentalPrice =
                                            sc.nextDouble();

                                    sc.nextLine();

                                    System.out.print(
                                            "Fuel Type: "
                                    );

                                    String fuelType =
                                            sc.nextLine();

                                    System.out.print(
                                            "Registration Number: "
                                    );

                                    String regNumber =
                                            sc.nextLine();

                                    Vehicle vehicle =
                                            new Vehicle(
                                                    vehicleName,
                                                    brand,
                                                    model,
                                                    vehicleType,
                                                    rentalPrice,
                                                    "Available",
                                                    fuelType,
                                                    regNumber
                                            );

                                    boolean addResult =
                                            vehicleDAO.addVehicle(vehicle);

                                    if (addResult) {

                                        System.out.println(
                                                "Vehicle Added Successfully!"
                                        );

                                    } else {

                                        System.out.println(
                                                "Failed to Add Vehicle!"
                                        );
                                    }

                                    break;

                                // VIEW VEHICLES
                                case 2:

                                    ArrayList<Vehicle> vehicleList =
                                            vehicleDAO.getAllVehicles();

                                    System.out.println(
                                            "\n===== ALL VEHICLES ====="
                                    );

                                    for (Vehicle v : vehicleList) {

                                        System.out.println(
                                                "-----------------------"
                                        );

                                        System.out.println(
                                                "ID: " + v.getVehicleId()
                                        );

                                        System.out.println(
                                                "Name: " + v.getVehicleName()
                                        );

                                        System.out.println(
                                                "Brand: " + v.getBrand()
                                        );

                                        System.out.println(
                                                "Price: " + v.getRentalPricePerDay()
                                        );

                                        System.out.println(
                                                "Status: " + v.getAvailabilityStatus()
                                        );
                                    }

                                    break;

                                // UPDATE VEHICLE
                                case 3:

                                    System.out.print(
                                            "Enter Vehicle ID: "
                                    );

                                    int updateId =
                                            sc.nextInt();

                                    System.out.print(
                                            "Enter New Price: "
                                    );

                                    double newPrice =
                                            sc.nextDouble();

                                    sc.nextLine();

                                    System.out.print(
                                            "Enter New Status: "
                                    );

                                    String newStatus =
                                            sc.nextLine();

                                    boolean updateResult =
                                            vehicleDAO.updateVehicle(
                                                    updateId,
                                                    newPrice,
                                                    newStatus
                                            );

                                    if (updateResult) {

                                        System.out.println(
                                                "Vehicle Updated!"
                                        );

                                    } else {

                                        System.out.println(
                                                "Update Failed!"
                                        );
                                    }

                                    break;

                                // DELETE VEHICLE
                                case 4:

                                    System.out.print(
                                            "Enter Vehicle ID: "
                                    );

                                    int deleteId =
                                            sc.nextInt();

                                    boolean deleteResult =
                                            vehicleDAO.deleteVehicle(deleteId);

                                    if (deleteResult) {

                                        System.out.println(
                                                "Vehicle Deleted!"
                                        );

                                    } else {

                                        System.out.println(
                                                "Delete Failed!"
                                        );
                                    }

                                    break;

                                // VIEW PAYMENTS
                                case 5:

                                    ArrayList<Payment> paymentList =
                                            paymentDAO.getAllPayments();

                                    System.out.println(
                                            "\n===== PAYMENTS ====="
                                    );

                                    for (Payment p : paymentList) {

                                        System.out.println(
                                                "-------------------"
                                        );

                                        System.out.println(
                                                "Payment ID: " + p.getPaymentId()
                                        );

                                        System.out.println(
                                                "Booking ID: " + p.getBookingId()
                                        );

                                        System.out.println(
                                                "Amount: " + p.getAmount()
                                        );

                                        System.out.println(
                                                "Status: " + p.getPaymentStatus()
                                        );
                                    }

                                    break;

                                // LOGOUT
                                case 6:

                                    System.out.println(
                                            "Admin Logged Out!"
                                    );

                                    break;

                                default:

                                    System.out.println(
                                            "Invalid Choice!"
                                    );
                            }

                            if (adminChoice == 6) {
                                break;
                            }
                        }

                    } else {

                        // USER LOGIN
                        User loggedInUser =
                                userDAO.loginUser(
                                        loginEmail,
                                        loginPassword
                                );

                        if (loggedInUser != null) {

                            System.out.println(
                                    "Login Successful!"
                            );

                            while (true) {

                                System.out.println(
                                        "\n===== USER MENU ====="
                                );

                                System.out.println(
                                        "1. View Vehicles"
                                );

                                System.out.println(
                                        "2. Search Vehicle"
                                );

                                System.out.println(
                                        "3. Book Vehicle"
                                );

                                System.out.println(
                                        "4. View My Bookings"
                                );

                                System.out.println(
                                        "5. Make Payment"
                                );

                                System.out.println(
                                        "6. Logout"
                                );

                                System.out.print(
                                        "Enter Choice: "
                                );

                                int userChoice =
                                        sc.nextInt();

                                sc.nextLine();

                                switch (userChoice) {

                                    // VIEW VEHICLES
                                    case 1:

                                        ArrayList<Vehicle> vehicles =
                                                vehicleDAO.getAllVehicles();

                                        for (Vehicle v : vehicles) {

                                            System.out.println(
                                                    "------------------"
                                            );

                                            System.out.println(
                                                    "ID: " + v.getVehicleId()
                                            );

                                            System.out.println(
                                                    "Name: " + v.getVehicleName()
                                            );

                                            System.out.println(
                                                    "Brand: " + v.getBrand()
                                            );

                                            System.out.println(
                                                    "Price: " + v.getRentalPricePerDay()
                                            );

                                            System.out.println(
                                                    "Status: " + v.getAvailabilityStatus()
                                            );
                                        }

                                        break;

                                    // SEARCH VEHICLE
                                    case 2:

                                        System.out.print(
                                                "Enter Vehicle ID: "
                                        );

                                        int searchId =
                                                sc.nextInt();

                                        Vehicle searchedVehicle =
                                                vehicleDAO.searchVehicleById(searchId);

                                        if (searchedVehicle != null) {

                                            System.out.println(
                                                    "Vehicle Found!"
                                            );

                                            System.out.println(
                                                    "Name: " +
                                                    searchedVehicle.getVehicleName()
                                            );

                                            System.out.println(
                                                    "Brand: " +
                                                    searchedVehicle.getBrand()
                                            );

                                        } else {

                                            System.out.println(
                                                    "Vehicle Not Found!"
                                            );
                                        }

                                        break;

                                    // BOOK VEHICLE
                                    case 3:

                                        System.out.print(
                                                "Enter Vehicle ID: "
                                        );

                                        int vehicleId =
                                                sc.nextInt();

                                        sc.nextLine();

                                        System.out.print(
                                                "Enter Start Date (YYYY-MM-DD): "
                                        );

                                        String startDate =
                                                sc.nextLine();

                                        System.out.print(
                                                "Enter End Date (YYYY-MM-DD): "
                                        );

                                        String endDate =
                                                sc.nextLine();

                                        System.out.print(
                                                "Enter Total Amount: "
                                        );

                                        double totalAmount =
                                                sc.nextDouble();

                                        String bookingDate =
                                                LocalDate.now().toString();

                                        Booking booking =
                                                new Booking(
                                                        loggedInUser.getUserId(),
                                                        vehicleId,
                                                        bookingDate,
                                                        startDate,
                                                        endDate,
                                                        totalAmount,
                                                        "Booked"
                                                );

                                        boolean bookingResult =
                                                bookingDAO.bookVehicle(booking);

                                        if (bookingResult) {

                                            vehicleDAO.updateVehicleStatus(
                                                    vehicleId,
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

                                        break;

                                    // VIEW MY BOOKINGS
                                    case 4:

                                        ArrayList<Booking> bookingList =
                                                bookingDAO.getBookingsByUserId(
                                                        loggedInUser.getUserId()
                                                );

                                        for (Booking b : bookingList) {

                                            System.out.println(
                                                    "------------------"
                                            );

                                            System.out.println(
                                                    "Booking ID: " +
                                                    b.getBookingId()
                                            );

                                            System.out.println(
                                                    "Vehicle ID: " +
                                                    b.getVehicleId()
                                            );

                                            System.out.println(
                                                    "Amount: " +
                                                    b.getTotalAmount()
                                            );

                                            System.out.println(
                                                    "Status: " +
                                                    b.getBookingStatus()
                                            );
                                        }

                                        break;

                                    // MAKE PAYMENT
                                    case 5:

                                        System.out.print(
                                                "Enter Booking ID: "
                                        );

                                        int bookingId =
                                                sc.nextInt();

                                        System.out.print(
                                                "Enter Amount: "
                                        );

                                        double amount =
                                                sc.nextDouble();

                                        sc.nextLine();

                                        System.out.print(
                                                "Payment Method: "
                                        );

                                        String method =
                                                sc.nextLine();

                                        Payment payment =
                                                new Payment(
                                                        bookingId,
                                                        amount,
                                                        LocalDate.now().toString(),
                                                        method,
                                                        "Paid"
                                                );

                                        boolean paymentResult =
                                                paymentDAO.makePayment(payment);

                                        if (paymentResult) {

                                            System.out.println(
                                                    "Payment Successful!"
                                            );

                                        } else {

                                            System.out.println(
                                                    "Payment Failed!"
                                            );
                                        }

                                        break;

                                    // LOGOUT
                                    case 6:

                                        System.out.println(
                                                "User Logged Out!"
                                        );

                                        break;

                                    default:

                                        System.out.println(
                                                "Invalid Choice!"
                                        );
                                }

                                if (userChoice == 6) {
                                    break;
                                }
                            }

                        } else {

                            System.out.println(
                                    "Invalid Email or Password!"
                            );
                        }
                    }

                    break;

                // EXIT
                case 3:

                    System.out.println(
                            "Thank You!"
                    );

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice!"
                    );
            }
        }
    }
}