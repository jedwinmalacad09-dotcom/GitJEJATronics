class OrderRecord {
    private String orderId;
    private String customerName;
    private String sku;
    private String itemName;
    private int quantity;
    private double totalAmount;
    private String status;

    public OrderRecord(String orderId, String customerName, String sku, String itemName, int quantity, double totalAmount, String status) {
        setOrderId(orderId);
        setCustomerName(customerName);
        setSku(sku);
        setItemName(itemName);
        setQuantity(quantity);
        setTotalAmount(totalAmount);
        setStatus(status);
    }

    public String getOrderId() {
        return orderId;
    }

    public final void setOrderId(String orderId) {
        if (orderId == null || orderId.trim().isEmpty()) {
            throw new IllegalArgumentException("Order ID must not be empty.");
        }
        this.orderId = orderId.trim();
    }

    public String getCustomerName() {
        return customerName;
    }

    public final void setCustomerName(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name must not be empty.");
        }
        this.customerName = customerName.trim();
    }

    public String getSku() {
        return sku;
    }

    public final void setSku(String sku) {
        if (sku == null || sku.trim().isEmpty()) {
            throw new IllegalArgumentException("SKU must not be empty.");
        }
        this.sku = sku.trim().toUpperCase();
    }

    public String getItemName() {
        return itemName;
    }

    public final void setItemName(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name must not be empty.");
        }
        this.itemName = itemName.trim();
    }

    public int getQuantity() {
        return quantity;
    }

    public final void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0 units.");
        }
        this.quantity = quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public final void setTotalAmount(double totalAmount) {
        if (totalAmount < 0.0) {
            throw new IllegalArgumentException("Total amount cannot be negative.");
        }
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public final void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status must not be empty.");
        }
        this.status = status.trim();
    }

    @Override
    public String toString() {
        return String.format("Order ID: %s | Customer: %s | Item: %s (%s) | Qty: %d units | Total: PHP %.2f | Status: %s",
                getOrderId(), getCustomerName(), getItemName(), getSku(), getQuantity(), getTotalAmount(), getStatus());
    }
}