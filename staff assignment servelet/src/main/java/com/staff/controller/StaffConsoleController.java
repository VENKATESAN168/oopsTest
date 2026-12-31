package com.staff.controller;

import com.staff.model.Staffmodel;
import com.staff.service.StaffService;

import java.util.Scanner;

/**
 * Console-based controller for running Staff Registration and Login without a servlet container.
 */
public class StaffConsoleController {
    private static final StaffService staffService = new StaffService();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Staff Management System ===");
                System.out.println("1. Staff Registration");
                System.out.println("2. Staff Login");
                System.out.println("3. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        handleRegistration(scanner);
                        break;
                    case "2":
                        handleLogin(scanner);
                        break;
                    case "3":
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }

    private static void handleRegistration(Scanner scanner) {
        Staffmodel staff = new Staffmodel();
        System.out.print("Enter Staff ID: ");
        staff.setStaffId(scanner.nextLine().trim());
        System.out.print("Enter Staff Name: ");
        staff.setStaffName(scanner.nextLine().trim());
        System.out.print("Enter Staff Role: ");
        staff.setStaffRole(scanner.nextLine().trim());
        System.out.print("Enter Staff Password: ");
        staff.setStaffPassword(scanner.nextLine().trim());
        System.out.print("Enter Staff Email: ");
        staff.setStaffEmail(scanner.nextLine().trim());

        String message = staffService.registerStaff(staff);
        System.out.println(message);
    }

    private static void handleLogin(Scanner scanner) {
        System.out.print("Enter Staff ID: ");
        String staffId = scanner.nextLine().trim();
        System.out.print("Enter Staff Password: ");
        String staffPassword = scanner.nextLine().trim();

        String message = staffService.loginStaff(staffId, staffPassword);
        System.out.println(message);
    }
}
