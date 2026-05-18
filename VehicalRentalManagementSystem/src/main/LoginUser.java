package main;

import java.util.Scanner;

import dao.UserDAO;
import model.User;

public class LoginUser {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== USER LOGIN =====");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        UserDAO dao = new UserDAO();

        User user = dao.loginUser(email, password);
if (user != null) {

    System.out.println("Login Successful!");

    System.out.println("Welcome, " + user.getFullName());

    System.out.println("Your Email: " + user.getEmail());

} else {

    System.out.println("Invalid Email or Password!");

}

        sc.close();
    }
}