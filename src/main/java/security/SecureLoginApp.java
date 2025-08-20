package security;

import java.util.Scanner;

public class SecureLoginApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserDatabase userDb = new UserDatabase();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Secure Login System ===");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("0) Exit");
            System.out.print("Choose option: ");

            int choice = scanner.hasNextInt() ? scanner.nextInt() : -1;
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter username: ");
                        String u = scanner.nextLine();
                        System.out.print("Enter password: ");
                        String p = scanner.nextLine();
                        userDb.register(u, p);
                    }
                    case 2 -> {
                        System.out.print("Enter username: ");
                        String u = scanner.nextLine();
                        System.out.print("Enter password: ");
                        String p = scanner.nextLine();
                        if (userDb.authenticate(u, p)) System.out.println("✅ Login successful. Welcome, " + u + "!");
                        else System.out.println("Invalid credentials.");
                    }
                    case 0 -> { running = false; System.out.println("Goodbye!"); }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}

