/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapplicationp1;
import java.util.Scanner;
/**
 *
 * @author Student kename oreratile
 */
public class ChatApplicationP1 {
   





    // The stored user data
    private String storedFirstName;
    private String storedLastName;
    private String storedUsername;
    private String storedPassword;
    private String storedCellPhone;

    // Check username
    // Returns true if username contains an underscore '_' AND is 5 characters or less.
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Password verification
    // Must contain at least 8 characters, one capital letter, one digit, and one special character
    public boolean checkPasswordComplexity(String password) {
        return password.matches("(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,}$");
    }

    // Cell phone number verification
    public boolean checkCellPhoneNumber(String cellPhone) {
        return cellPhone.matches("\\+27[1-9][0-9]{8}");
    }

    // Registering user
    public String registerUser(String firstName, String lastName, String username, String password, String cellPhone) {
        // Check username
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length";
        }

        // Check password
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character";
        }

        // Check cell phone
        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number incorrectly formatted or does not contain international code. Please use format: +27XXXXXXXXX";
        }

        // Save details if all correct
        storedFirstName = firstName;
        storedLastName = lastName;
        storedUsername = username;
        storedPassword = password;
        storedCellPhone = cellPhone;

        return "User registered successfully!";
    }

    // User login
    // Returns true if the entered username and password match the stored ones
    public boolean loginUser(String username, String password) {
        // Make sure someone has registered first
        if (storedUsername == null) return false;
        return storedUsername.equals(username) && storedPassword.equals(password);
    }

    // Returns the welcome message if login succeeds, otherwise display error message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + storedFirstName + " " + storedLastName + ", it is great to see you.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ChatApplicationP1 app = new ChatApplicationP1();

        // REGISTRATION
        System.out.println("-----REGISTRATION ---");

        // Get user to input first name
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        // Get user to enter last name
        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();

        // Get user to enter username
        System.out.print("Enter your username (must contain '_' and be <= 5 characters): ");
        String username = input.nextLine();

        // Get user to enter password
        System.out.print("Enter your password (8+ chars, one capital, one number, one special): ");
        String password = input.nextLine();

        // Get user to enter SA phone number
        System.out.print("Enter your SA cell phone number (format +27XXXXXXXXX): ");
        String cellPhone = input.nextLine();

        // Attempt registration
        String regResult = app.registerUser(firstName, lastName, username, password, cellPhone);
        System.out.println(regResult);

        // If registration failed, stop the program
        if (!regResult.equals("User registered successfully!")) {
            System.out.println("Registration failed. Please try again.");
            input.close();
            return;
        }

        System.out.println("Registration successful. You can now log in.");

        // LOGIN
        System.out.println("\n=== LOGIN ===");
        System.out.print("Enter your username: ");
        String loginUsername = input.nextLine();

        System.out.print("Enter your password: ");
        String loginPassword = input.nextLine();

        // Check login and display the correct message
        String loginStatus = app.returnLoginStatus(loginUsername, loginPassword);
        System.out.println(loginStatus);

        input.close();
    }
}


