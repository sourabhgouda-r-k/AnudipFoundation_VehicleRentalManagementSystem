package main;

import java.util.Scanner;

import dao.UserDAO;
import model.User;

public class RegisterUser {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== USER REGISTRATION =====");

        System.out.print("Enter Full Name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        // Create User Object
        User user = new User(
                fullName,
                email,
                phone,
                password,
                address
        );

        // DAO Object
        UserDAO dao = new UserDAO();

        boolean result = dao.registerUser(user);

        if (result) {

            System.out.println("Registration Successful!");

        } else {

            System.out.println("Registration Failed!");

        }

        sc.close();
    }
}