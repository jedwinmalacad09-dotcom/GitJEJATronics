abstract class ElectronicProduct implements Billable {
    private String sku;
    private String itemName;
    private String subCategory;
    private double unitPrice;
    private int stockQuantity;

    public ElectronicProduct(String sku, String itemName, String subCategory, double unitPrice, int stockQuantity) {
        setSku(sku);
        setItemName(itemName);
        setSubCategory(subCategory);
        setUnitPrice(unitPrice);
        setStockQuantity(stockQuantity);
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
            throw new IllegalArgumentException("Product name must not be empty.");
        }
        this.itemName = itemName.trim();
    }

    public String getSubCategory() {
        return subCategory;
    }

    public final void setSubCategory(String subCategory) {
        if (subCategory == null || subCategory.trim().isEmpty()) {
            throw new IllegalArgumentException("Sub-category must not be empty.");
        }
        this.subCategory = subCategory.trim();
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public final void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0.0) {
            throw new IllegalArgumentException("Unit price must be greater than PHP 0.00.");
        }
        this.unitPrice = unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public final void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
        this.stockQuantity = stockQuantity;
    }

    public void reduceStock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Order quantity must be at least 1 unit.");
        }
        if (qty > this.stockQuantity) {
            throw new IllegalArgumentException("Insufficient stock. Available Stock: " + this.stockQuantity + " units.");
        }
        setStockQuantity(this.stockQuantity - qty);
    }

    public void addStock(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("Restock quantity must be at least 1 unit.");
        }
        setStockQuantity(this.stockQuantity + qty);
    }

    public double getCategoryFeeRate() {
        return 0.0;
    }

    @Override
    public double calculateLineTotal(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0 units.");
        }
        double subtotal = getUnitPrice() * quantity;
        return subtotal + (subtotal * getCategoryFeeRate());
    }

    public String getCustomerLine() {
        return String.format("  [%s] %s — PHP %.2f (%d units left)",
                getSku(), getItemName(), getUnitPrice(), getStockQuantity());
    }

    public String getStaffLine() {
        return String.format("[%s] %s | Category: %s (%s) | Unit Price: PHP %.2f | Stock: %d units | Fee Rate: %.1f percent",
                getSku(), getItemName(), getCategoryName(), getSubCategory(), getUnitPrice(), getStockQuantity(), getCategoryFeeRate() * 100.0);
    }
}