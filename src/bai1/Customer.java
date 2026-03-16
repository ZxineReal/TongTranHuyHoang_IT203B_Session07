package bai1;

public class Customer {
    private String customerName;
    private String email;
    private String address;

    public Customer() {
    }

    public Customer(String customerName, String email, String address) {
        this.customerName = customerName;
        this.email = email;
        this.address = address;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
