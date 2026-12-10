// JEJATronics Store System

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LoginManager loginManager = new LoginManager();
        ElectronicsStoreEngine store = new ElectronicsStoreEngine("JEJATronics Store");

        Customer customer = new Customer("CUST-01", "Guest Customer", "Gold Member", 120000.00);
        StoreStaff staff = new StoreStaff("STF-01", "Jedwin Malacad", "Order & Inventory Operations", 0);

        System.out.println("============================================================");
        System.out.println("WELCOME TO " + store.getStoreName().toUpperCase());
        System.out.println("Type 'exit' at any prompt to stop the session immediately.");
        System.out.println("============================================================");

        while (loginManager.isSessionActive()) {
            System.out.println("\n=== LOGIN / ROLE SELECTION ===");
            System.out.println("  [1] Customer");
            System.out.println("  [2] Staff");
            System.out.println("  [exit] Stop session and show final summary");
            System.out.print("Select role (1 or 2) or type 'exit': ");

            String roleInput = loginManager.readInput(scanner);
            if (!loginManager.isSessionActive()) {
                break;
            }

            if (roleInput.equals("1")) {
                if (loginManager.authenticateCustomer(scanner, customer)) {
                    runCustomerMenu(scanner, loginManager, store, customer);
                }
            } else if (roleInput.equals("2")) {
                if (loginManager.authenticateStaff(scanner, staff)) {
                    runStaffMenu(scanner, loginManager, store, staff);
                }
            } else {
                System.out.println("\n[Error] Invalid input '" + roleInput + "'. Enter 1 for Customer, 2 for Staff, or 'exit' to stop the session.");
            }
        }

        store.printFinalSessionSummary(customer, staff);
        scanner.close();
    }

    private static void runCustomerMenu(Scanner scanner, LoginManager loginManager, ElectronicsStoreEngine store, Customer customer) {
        boolean inCustomerSession = true;
        while (loginManager.isSessionActive() && inCustomerSession) {
            System.out.println();
            customer.displayRoleBanner();
            System.out.println("Customer Actions:");
            System.out.println("  [1] View All Products (4 Categories)");
            System.out.println("  [2] Filter Products by Category (1 to 4)");
            System.out.println("  [3] Place an Order by SKU");
            System.out.println("  [4] Top Up Wallet Balance");
            System.out.println("  [0] Logout / Back to Login");
            System.out.println("  [exit] Stop Session");
            System.out.print("Choose an action: ");

            String choice = loginManager.readInput(scanner);
            if (!loginManager.isSessionActive()) {
                break;
            }

            try {
                switch (choice) {
                    case "1":
                        store.displayCatalogForCustomer(null);
                        break;
                    case "2":
                        System.out.print("Enter Category Number (1=Mobile & Wearables, 2=Computers & Peripherals, 3=Home Entertainment & Audio, 4=Smart Home & Appliances): ");
                        String catStr = loginManager.readInput(scanner);
                        if (!loginManager.isSessionActive()) {
                            return;
                        }
                        int catNum = Integer.parseInt(catStr);
                        if (catNum < 1 || catNum > 4) {
                            throw new IllegalArgumentException("Category number must be between 1 and 4.");
                        }
                        store.displayCatalogForCustomer(catNum);
                        break;
                    case "3":
                        store.displayCatalogForCustomer(null);
                        System.out.print("Enter Product SKU (e.g., MW-01, MW-02, CP-01, HA-01, SH-01): ");
                        String sku = loginManager.readInput(scanner);
                        if (!loginManager.isSessionActive()) {
                            return;
                        }
                        System.out.print("Enter Quantity in units: ");
                        String qtyStr = loginManager.readInput(scanner);
                        if (!loginManager.isSessionActive()) {
                            return;
                        }
                        int qty = Integer.parseInt(qtyStr);
                        store.placeCustomerOrder(customer, sku, qty);
                        break;
                    case "4":
                        System.out.print("Enter Top-Up Amount in PHP: ");
                        String amtStr = loginManager.readInput(scanner);
                        if (!loginManager.isSessionActive()) {
                            return;
                        }
                        double amount = Double.parseDouble(amtStr);
                        customer.addFunds(amount);
                        System.out.printf("Wallet topped up by PHP %.2f. New Wallet Balance: PHP %.2f%n", amount, customer.getWalletBalance());
                        break;
                    case "0":
                        inCustomerSession = false;
                        break;
                    default:
                        System.out.println("\n[Error] Unrecognized option '" + choice + "'. Please enter a valid menu option (0-4) or 'exit'.");
                        break;
                }
            } catch (NumberFormatException ex) {
                System.out.println("\n[Input Error] Please enter a valid numeric value (no letters or symbols where numbers are required).");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("\n[Transaction Error] " + ex.getMessage());
            }
        }
    }

    private static void runStaffMenu(Scanner scanner, LoginManager loginManager, ElectronicsStoreEngine store, StoreStaff staff) {
        boolean inStaffSession = true;
        while (loginManager.isSessionActive() && inStaffSession) {
            System.out.println();
            staff.displayRoleBanner();
            System.out.println("Staff Actions:");
            System.out.println("  [1] View Full Store Catalog");
            System.out.println("  [2] Fulfill Next Order in Queue (FIFO)");
            System.out.println("  [3] Restock Product by SKU");
            System.out.println("  [4] View Pending Queue & Activity Stack");
            System.out.println("  [0] Logout / Back to Login");
            System.out.println("  [exit] Stop Session");
            System.out.print("Choose an action: ");

            String choice = loginManager.readInput(scanner);
            if (!loginManager.isSessionActive()) {
                break;
            }

            try {
                switch (choice) {
                    case "1":
                        store.displayCatalogForStaff(null);
                        break;
                    case "2":
                        store.processNextOrder(staff);
                        break;
                    case "3":
                        store.displayCatalogForStaff(null);
                        System.out.print("Enter Product SKU to restock: ");
                        String sku = loginManager.readInput(scanner);
                        if (!loginManager.isSessionActive()) {
                            return;
                        }
                        System.out.print("Enter additional stock quantity in units: ");
                        String addStr = loginManager.readInput(scanner);
                        if (!loginManager.isSessionActive()) {
                            return;
                        }
                        int addQty = Integer.parseInt(addStr);
                        store.restockProduct(staff, sku, addQty);
                        break;
                    case "4":
                        store.displayQueueAndHistory();
                        break;
                    case "0":
                        inStaffSession = false;
                        break;
                    default:
                        System.out.println("\n[Error] Unrecognized option '" + choice + "'. Please enter a valid menu option (0-4) or 'exit'.");
                        break;
                }
            } catch (NumberFormatException ex) {
                System.out.println("\n[Input Error] Please enter a valid numeric value.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("\n[Operation Error] " + ex.getMessage());
            }
        }
    }
}