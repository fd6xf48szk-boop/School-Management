package Model;

public enum Role {
    ADMIN("Administrator"),
    SECRETARY("Secretary"),
    LIBRARIAN("Librarian"),
    SECURITY("Security Guard"),
    JANITOR("Janitor"),
    IT_SUPPORT("IT Support");
    
    private String displayName;
    
    Role(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
