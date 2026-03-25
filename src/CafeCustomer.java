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
    public String getFullCustomerData() {
        return customerId + " " + firstName + " " + lastName + " " + email;
    }
    public String toString() {
        return "CafeCustomer{customerId=" + customerId + ", firstName='" + firstName + "', lastName='" + lastName + "', email='" + email + "'}";
    }
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CafeCustomer other = (CafeCustomer) obj;
        return customerId == other.customerId || email.equals(other.email);
    }
}