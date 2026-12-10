class SmartHomeApplianceProduct extends ElectronicProduct {
    private String energyRating;

    public SmartHomeApplianceProduct(String sku, String itemName, String subCategory, double unitPrice, int stockQuantity, String energyRating) {
        super(sku, itemName, subCategory, unitPrice, stockQuantity);
        setEnergyRating(energyRating);
    }

    public String getEnergyRating() {
        return energyRating;
    }

    public final void setEnergyRating(String energyRating) {
        if (energyRating == null || energyRating.trim().isEmpty()) {
            throw new IllegalArgumentException("Energy rating must not be empty.");
        }
        this.energyRating = energyRating.trim();
    }

    @Override
    public String getCategoryName() {
        return "4. Smart Home & Appliances";
    }

    @Override
    public double getCategoryFeeRate() {
        return 0.03;
    }
}