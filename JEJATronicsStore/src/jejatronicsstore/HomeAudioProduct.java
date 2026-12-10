class HomeAudioProduct extends ElectronicProduct {
    private int powerWatts;

    public HomeAudioProduct(String sku, String itemName, String subCategory, double unitPrice, int stockQuantity, int powerWatts) {
        super(sku, itemName, subCategory, unitPrice, stockQuantity);
        setPowerWatts(powerWatts);
    }

    public int getPowerWatts() {
        return powerWatts;
    }

    public final void setPowerWatts(int powerWatts) {
        if (powerWatts < 0) {
            throw new IllegalArgumentException("Power rating cannot be negative.");
        }
        this.powerWatts = powerWatts;
    }

    @Override
    public String getCategoryName() {
        return "3. Home Entertainment & Audio";
    }

    @Override
    public double getCategoryFeeRate() {
        return 0.02;
    }
}