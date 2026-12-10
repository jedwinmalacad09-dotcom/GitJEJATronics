class StoreStaff extends User {
    private String department;
    private int processedOrdersCount;

    public StoreStaff(String userId, String fullName, String department, int processedOrdersCount) {
        super(userId, fullName, "Staff/Admin");
        setDepartment(department);
        setProcessedOrdersCount(processedOrdersCount);
    }

    public String getDepartment() {
        return department;
    }

    public final void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department must not be empty.");
        }
        this.department = department.trim();
    }

    public int getProcessedOrdersCount() {
        return processedOrdersCount;
    }

    public final void setProcessedOrdersCount(int processedOrdersCount) {
        if (processedOrdersCount < 0) {
            throw new IllegalArgumentException("Processed orders count cannot be negative.");
        }
        this.processedOrdersCount = processedOrdersCount;
    }

    public void incrementProcessedOrders() {
        setProcessedOrdersCount(this.processedOrdersCount + 1);
    }

    @Override
    public void displayRoleBanner() {
        System.out.println("=== JEJATRONICS STORE STAFF / ADMIN CONSOLE ===");
        System.out.println("Operator: " + getFullName() + " | ID: " + getUserId() + " | Department: " + getDepartment());
        System.out.println("Orders Fulfilled: " + getProcessedOrdersCount() + " orders");
    }
}