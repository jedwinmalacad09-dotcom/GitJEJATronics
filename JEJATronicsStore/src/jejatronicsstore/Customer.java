class Customer extends User {
    private String loyaltyTier;
    private double walletBalance;

    public Customer(String userId, String fullName, String loyaltyTier, double walletBalance) {
        super(userId, fullName, "Customer");
        setLoyaltyTier(loyaltyTier);
        setWalletBalance(walletBalance);
    }

    public String getLoyaltyTier() {
        return loyaltyTier;
    }

    public final void setLoyaltyTier(String loyaltyTier) {
        if (loyaltyTier == null || loyaltyTier.trim().isEmpty()) {
            throw new IllegalArgumentException("Loyalty tier must not be empty.");
        }
        this.loyaltyTier = loyaltyTier.trim();
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public final void setWalletBalance(double walletBalance) {
        if (walletBalance < 0.0) {
            throw new IllegalArgumentException("Wallet balance cannot be negative.");
        }
        this.walletBalance = walletBalance;
    }

    public void addFunds(double amount) {
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Top-up amount must be greater than PHP 0.00.");
        }
        setWalletBalance(this.walletBalance + amount);
    }

    public void deductFunds(double amount) {
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Charge amount must be greater than PHP 0.00.");
        }
        if (amount > this.walletBalance) {
            throw new IllegalStateException("Insufficient wallet balance for this transaction.");
        }
        setWalletBalance(this.walletBalance - amount);
    }

    @Override
    public void displayRoleBanner() {
        System.out.println("=== JEJATRONICS STORE CUSTOMER PORTAL ===");
        System.out.println("Account Holder: " + getFullName() + " | ID: " + getUserId() + " | Tier: " + getLoyaltyTier());
        System.out.printf("Wallet Balance: PHP %.2f%n", getWalletBalance());
    }
}