package org.example;

public class UserAuthenticator {

    private String storedPassword = "SecurePassword123!";

    public boolean login(String username, String password) {
        if (username == null || password == null) {
            return false;
        }

        // Basic logic to check credentials
        if (username.equalsIgnoreCase("admin") && password.equals(storedPassword)) {
            System.out.println("Access Granted for: " + username);
            return true;
        } else {
            System.out.println("Access Denied.");
            return false;
        }
    }
}
