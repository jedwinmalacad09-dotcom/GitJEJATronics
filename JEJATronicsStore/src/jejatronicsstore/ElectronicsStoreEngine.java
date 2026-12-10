import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class ElectronicsStoreEngine {
    private String storeName;
    private double totalRevenue;
    private int orderSequence;

    private final Map<String, ElectronicProduct> catalogBySku = new LinkedHashMap<>();
    private final Set<String> activeOrderIds = new HashSet<>();
    private final Queue<OrderRecord> fulfillmentQueue = new ArrayDeque<>();
    private final Deque<String> activityStack = new ArrayDeque<>();
    private final List<OrderRecord> completedOrders = new ArrayList<>();

    public ElectronicsStoreEngine(String storeName) {
        setStoreName(storeName);
        setTotalRevenue(0.0);
        setOrderSequence(100);
        seedCatalog();
    }

    public String getStoreName() {
        return storeName;
    }

    public final void setStoreName(String storeName) {
        if (storeName == null || storeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Store name must not be empty.");
        }
        this.storeName = storeName.trim();
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public final void setTotalRevenue(double totalRevenue) {
        if (totalRevenue < 0.0) {
            throw new IllegalArgumentException("Total revenue cannot be negative.");
        }
        this.totalRevenue = totalRevenue;
    }

    public int getOrderSequence() {
        return orderSequence;
    }

    public final void setOrderSequence(int orderSequence) {
        if (orderSequence < 0) {
            throw new IllegalArgumentException("Order sequence cannot be negative.");
        }
        this.orderSequence = orderSequence;
    }

    private void seedCatalog() {
        registerProduct(new MobileWearableProduct("MW-01", "iPhone 17", "Smartphones & Tablets", 54990.00, 8, 12));
        registerProduct(new MobileWearableProduct("MW-02", "Samsung Galaxy S25 Ultra", "Smartphones & Tablets", 75990.00, 6, 12));
        registerProduct(new MobileWearableProduct("MW-03", "iPad Air M3", "Smartphones & Tablets", 38990.00, 7, 12));
        registerProduct(new MobileWearableProduct("MW-04", "Anker 20000mAh Power Bank", "Mobile Accessories", 2490.00, 20, 18));
        registerProduct(new MobileWearableProduct("MW-05", "Apple Watch Series 10", "Wearable Tech", 24990.00, 9, 12));

        registerProduct(new ComputerPeripheralProduct("CP-01", "ASUS ROG Strix G16 Laptop", "Systems", 78500.00, 5, "RTX 4060, 16GB DDR5"));
        registerProduct(new ComputerPeripheralProduct("CP-02", "Logitech G Pro X Superlight 2", "Input & Output Gear", 8990.00, 15, "32K DPI Wireless Mouse"));
        registerProduct(new ComputerPeripheralProduct("CP-03", "Samsung 990 PRO 1TB NVMe SSD", "Storage & Components", 6450.00, 14, "7450 MB/s Read"));

        registerProduct(new HomeAudioProduct("HA-01", "LG C4 55-inch OLED TV", "TVs & Displays", 64900.00, 4, 165));
        registerProduct(new HomeAudioProduct("HA-02", "Sony WH-1000XM5 Headphones", "Personal Audio", 18990.00, 11, 15));
        registerProduct(new HomeAudioProduct("HA-03", "JBL Flip 6 Bluetooth Speaker", "Speakers & Home Theater", 6290.00, 16, 30));

        registerProduct(new SmartHomeApplianceProduct("SH-01", "TP-Link Tapo Smart Security Camera", "Smart Home", 1890.00, 22, "5V DC Low Power"));
        registerProduct(new SmartHomeApplianceProduct("SH-02", "Xiaomi Robot Vacuum X20+", "Small Appliances", 22990.00, 6, "5-Star Smart Clean"));
        registerProduct(new SmartHomeApplianceProduct("SH-03", "Panasonic Twin Inverter Refrigerator", "Major Appliances", 31500.00, 5, "5-Star Energy Rated"));
    }

    public void registerProduct(ElectronicProduct product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        catalogBySku.put(product.getSku(), product);
    }

    public void displayCatalogForCustomer(Integer categoryFilter) {
        System.out.println("\n============================================================");
        System.out.println(getStoreName().toUpperCase() + " - PRODUCT LIST");
        System.out.println("============================================================");
        String currentCategory = "";
        for (ElectronicProduct item : catalogBySku.values()) {
            if (categoryFilter == null || item.getCategoryName().startsWith(categoryFilter + ".")) {
                if (!item.getCategoryName().equals(currentCategory)) {
                    currentCategory = item.getCategoryName();
                    System.out.println("\n" + currentCategory);
                    System.out.println("------------------------------------------------------------");
                }
                System.out.println(item.getCustomerLine());
            }
        }
        System.out.println("\n============================================================");
    }

    public void displayCatalogForStaff(Integer categoryFilter) {
        System.out.println("\n============================================================");
        System.out.println("FULL INVENTORY CATALOG - " + getStoreName());
        System.out.println("============================================================");
        for (ElectronicProduct item : catalogBySku.values()) {
            if (categoryFilter == null || item.getCategoryName().startsWith(categoryFilter + ".")) {
                System.out.println(item.getStaffLine());
                if (item instanceof MobileWearableProduct) {
                    MobileWearableProduct mw = (MobileWearableProduct) item;
                    System.out.println("    Warranty Period: " + mw.getWarrantyMonths() + " months");
                } else if (item instanceof ComputerPeripheralProduct) {
                    ComputerPeripheralProduct cp = (ComputerPeripheralProduct) item;
                    System.out.println("    Specification Highlight: " + cp.getSpecHighlight());
                } else if (item instanceof HomeAudioProduct) {
                    HomeAudioProduct ha = (HomeAudioProduct) item;
                    System.out.println("    Power Rating: " + ha.getPowerWatts() + " watts");
                } else if (item instanceof SmartHomeApplianceProduct) {
                    SmartHomeApplianceProduct sh = (SmartHomeApplianceProduct) item;
                    System.out.println("    Energy Rating: " + sh.getEnergyRating());
                }
            }
        }
        System.out.println("------------------------------------------------------------");
    }

    public void placeCustomerOrder(Customer customer, String skuInput, int quantity) {
        if (skuInput == null || skuInput.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU cannot be blank.");
        }
        String cleanSku = skuInput.trim().toUpperCase();
        ElectronicProduct product = catalogBySku.get(cleanSku);
        if (product == null) {
            throw new IllegalArgumentException("No product found with SKU '" + cleanSku + "'.");
        }

        Billable billableItem = product;
        double lineTotal = billableItem.calculateLineTotal(quantity);

        if (quantity > product.getStockQuantity()) {
            throw new IllegalArgumentException("Requested Quantity: " + quantity + " units exceeds Available Stock: " + product.getStockQuantity() + " units.");
        }
        if (lineTotal > customer.getWalletBalance()) {
            throw new IllegalArgumentException(String.format("Order Total: PHP %.2f exceeds Wallet Balance: PHP %.2f.", lineTotal, customer.getWalletBalance()));
        }

        setOrderSequence(getOrderSequence() + 1);
        String orderId = "ORD-" + getOrderSequence();
        if (!activeOrderIds.add(orderId)) {
            throw new IllegalStateException("Duplicate Order ID generated: " + orderId);
        }

        product.reduceStock(quantity);
        customer.deductFunds(lineTotal);
        setTotalRevenue(getTotalRevenue() + lineTotal);

        OrderRecord order = new OrderRecord(
                orderId,
                customer.getFullName(),
                product.getSku(),
                product.getItemName(),
                quantity,
                lineTotal,
                "Queued for Fulfillment"
        );
        fulfillmentQueue.offer(order);

        String logEntry = String.format("Placed %s by %s | SKU: %s | Qty: %d units | Amount: PHP %.2f",
                orderId, customer.getFullName(), product.getSku(), quantity, lineTotal);
        activityStack.push(logEntry);

        System.out.println("\n*** JEJATRONICS STORE ORDER PLACED SUCCESSFULLY ***");
        System.out.println(order);
        System.out.printf("Remaining Wallet Balance: PHP %.2f%n", customer.getWalletBalance());
        System.out.println("Queued Orders Count: " + fulfillmentQueue.size() + " orders");
        System.out.println("------------------------------------------------------------");
    }

    public void processNextOrder(StoreStaff staff) {
        if (fulfillmentQueue.isEmpty()) {
            System.out.println("\n--- Queue Status ---");
            System.out.println("Pending Orders in Queue: 0 orders. Nothing to fulfill right now.");
            System.out.println("------------------------------------------------------------");
            return;
        }
        OrderRecord nextOrder = fulfillmentQueue.poll();
        nextOrder.setStatus("Completed & Dispatched");
        completedOrders.add(nextOrder);
        staff.incrementProcessedOrders();

        String logEntry = String.format("Fulfilled %s by Operator %s | Amount: PHP %.2f",
                nextOrder.getOrderId(), staff.getFullName(), nextOrder.getTotalAmount());
        activityStack.push(logEntry);

        System.out.println("\n*** JEJATRONICS STORE ORDER FULFILLED ***");
        System.out.println(nextOrder);
        System.out.println("Fulfilled By Operator: " + staff.getFullName());
        System.out.println("Remaining Queue Size: " + fulfillmentQueue.size() + " orders");
        System.out.println("Staff Fulfilled Total: " + staff.getProcessedOrdersCount() + " orders");
        System.out.println("------------------------------------------------------------");
    }

    public void restockProduct(StoreStaff staff, String skuInput, int addUnits) {
        if (skuInput == null || skuInput.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU cannot be blank.");
        }
        String cleanSku = skuInput.trim().toUpperCase();
        ElectronicProduct product = catalogBySku.get(cleanSku);
        if (product == null) {
            throw new IllegalArgumentException("No product found with SKU '" + cleanSku + "'.");
        }
        product.addStock(addUnits);

        String logEntry = String.format("Restocked %s (+%d units) by Operator %s | New Stock: %d units",
                product.getSku(), addUnits, staff.getFullName(), product.getStockQuantity());
        activityStack.push(logEntry);

        System.out.println("\n*** JEJATRONICS STORE INVENTORY UPDATED ***");
        System.out.println("Product: " + product.getItemName() + " (" + product.getSku() + ")");
        System.out.println("Updated By Operator: " + staff.getFullName());
        System.out.println("Added Quantity: " + addUnits + " units");
        System.out.println("Updated Stock Level: " + product.getStockQuantity() + " units");
        System.out.println("------------------------------------------------------------");
    }

    public void displayQueueAndHistory() {
        System.out.println("\n=== JEJATRONICS STORE QUEUE & RECENT ACTIVITY LOG ===");
        System.out.println("Pending Fulfillment Queue (" + fulfillmentQueue.size() + " orders):");
        if (fulfillmentQueue.isEmpty()) {
            System.out.println("  [No pending orders in queue]");
        } else {
            int pos = 1;
            for (OrderRecord rec : fulfillmentQueue) {
                System.out.println("  Order #" + pos + ": " + rec);
                pos++;
            }
        }

        System.out.println("\nRecent Activity Stack (Latest First, " + activityStack.size() + " entries):");
        if (activityStack.isEmpty()) {
            System.out.println("  [No recent activity recorded]");
        } else {
            for (String entry : activityStack) {
                System.out.println("  - " + entry);
            }
        }
        System.out.println("------------------------------------------------------------");
    }

    public void printFinalSessionSummary(Customer customer, StoreStaff staff) {
        System.out.println("\n============================================================");
        System.out.println("FINAL SESSION SUMMARY - " + getStoreName());
        System.out.println("============================================================");
        System.out.println("Last Logged-In Customer: " + customer.getFullName());
        System.out.println("Current Operator Name: " + staff.getFullName());
        System.out.println("Unique Order IDs Tracked: " + activeOrderIds.size() + " IDs");
        System.out.println("Completed Orders: " + completedOrders.size() + " orders");
        System.out.println("Pending Orders Remaining in Queue: " + fulfillmentQueue.size() + " orders");
        System.out.printf("Recorded Store Revenue: PHP %.2f%n", getTotalRevenue());
        System.out.printf("Customer Ending Wallet Balance: PHP %.2f%n", customer.getWalletBalance());
        System.out.println("Staff Orders Fulfilled: " + staff.getProcessedOrdersCount() + " orders");
        System.out.println("============================================================");
        System.out.println("Session stopped cleanly via 'exit'. Thank you for using " + getStoreName() + ".");
    }
}