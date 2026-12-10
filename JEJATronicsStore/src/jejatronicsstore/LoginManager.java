import java.util.Scanner;

class LoginManager {
    private boolean sessionActive = true;

    public boolean isSessionActive() {
        return sessionActive;
    }

    public void stopSession() {
        this.sessionActive = false;
    }

    public String readInput(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            stopSession();
            return "";
        }
        String input = scanner.nextLine().trim();
        if (input.equalsIgnoreCase("exit")) {
            stopSession();
            return "";
        }
        return input;
    }

    public boolean authenticateCustomer(Scanner scanner, Customer customer) {
        System.out.println("\n--- CUSTOMER LOGIN ---");
        System.out.print("Enter Customer Name (or 'exit' to stop): ");
        String custName = readInput(scanner);
        if (!sessionActive) {
            return false;
        }
        try {
            customer.setFullName(custName);
            System.out.println("Logged in as Customer: " + customer.getFullName());
            return true;
        } catch (IllegalArgumentException ex) {
            System.out.println("\n[Login Error] " + ex.getMessage());
            return false;
        }
    }

    public boolean authenticateStaff(Scanner scanner, StoreStaff staff) {
        System.out.println("\n--- STAFF LOGIN ---");
        System.out.print("Enter Staff Name (or 'exit' to stop): ");
        String staffName = readInput(scanner);
        if (!sessionActive) {
            return false;
        }
        try {
            staff.setFullName(staffName);
            System.out.println("Operator Name set to: " + staff.getFullName());
            return true;
        } catch (IllegalArgumentException ex) {
            System.out.println("\n[Login Error] " + ex.getMessage());
            return false;
        }
    }
}