public class CafeCustomer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String email;

    public CafeCustomer(int customerId, String firstName, String lastName, String email) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Cafe Customer: " +
                "customerId - " + customerId +
                ", firstName - " + firstName  +
                ", lastName - " + lastName +
                ", email - " + email;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof CafeCustomer that)) return false;

        return customerId == that.customerId;
    }

    @Override
    public int hashCode() {
        return customerId;
    }
}
