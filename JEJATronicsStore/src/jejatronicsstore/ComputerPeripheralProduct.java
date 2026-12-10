class ComputerPeripheralProduct extends ElectronicProduct {
    private String specHighlight;

    public ComputerPeripheralProduct(String sku, String itemName, String subCategory, double unitPrice, int stockQuantity, String specHighlight) {
        super(sku, itemName, subCategory, unitPrice, stockQuantity);
        setSpecHighlight(specHighlight);
    }

    public String getSpecHighlight() {
        return specHighlight;
    }

    public final void setSpecHighlight(String specHighlight) {
        if (specHighlight == null || specHighlight.trim().isEmpty()) {
            throw new IllegalArgumentException("Specification highlight must not be empty.");
        }
        this.specHighlight = specHighlight.trim();
    }

    @Override
    public String getCategoryName() {
        return "2. Computers & Peripherals";
    }

    @Override
    public double getCategoryFeeRate() {
        return 0.015;
    }
}