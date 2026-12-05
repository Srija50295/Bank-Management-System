package model;

public class Customer {
    private final int customerId;
    private final String name;
    private final String mobile;
    private final String email;

    public Customer(int customerId, String name, String mobile, String email) {
        this.customerId = customerId;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getEmail() { return email; }
}
