abstract class User {
    private String userId;
    private String fullName;
    private String roleName;

    public User(String userId, String fullName, String roleName) {
        setUserId(userId);
        setFullName(fullName);
        setRoleName(roleName);
    }

    public String getUserId() {
        return userId;
    }

    public final void setUserId(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID must not be empty.");
        }
        this.userId = userId.trim();
    }

    public String getFullName() {
        return fullName;
    }

    public final void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name must not be empty.");
        }
        this.fullName = fullName.trim();
    }

    public String getRoleName() {
        return roleName;
    }

    public final void setRoleName(String roleName) {
        if (roleName == null || roleName.trim().isEmpty()) {
            throw new IllegalArgumentException("Role name must not be empty.");
        }
        this.roleName = roleName.trim();
    }

    public abstract void displayRoleBanner();
}