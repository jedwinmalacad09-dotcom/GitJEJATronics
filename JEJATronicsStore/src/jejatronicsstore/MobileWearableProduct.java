class MobileWearableProduct extends ElectronicProduct {
    private int warrantyMonths;

    public MobileWearableProduct(String sku, String itemName, String subCategory, double unitPrice, int stockQuantity, int warrantyMonths) {
        super(sku, itemName, subCategory, unitPrice, stockQuantity);
        setWarrantyMonths(warrantyMonths);
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public final void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("Warranty duration cannot be negative.");
        }
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getCategoryName() {
        return "1. Mobile & Wearables";
    }

    @Override
    public double getCategoryFeeRate() {
        return 0.01;
    }
}