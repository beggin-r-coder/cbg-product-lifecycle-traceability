package com.tcs.plts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class CustomerEntity extends BaseEntity {

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;
    private String shippingAddress;

    public CustomerEntity() {}

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public static CustomerEntityBuilder builder() { return new CustomerEntityBuilder(); }

    public static class CustomerEntityBuilder {
        private CustomerEntity c = new CustomerEntity();
        public CustomerEntityBuilder fullName(String name) { c.setFullName(name); return this; }
        public CustomerEntityBuilder email(String email) { c.setEmail(email); return this; }
        public CustomerEntityBuilder phone(String phone) { c.setPhone(phone); return this; }
        public CustomerEntityBuilder shippingAddress(String addr) { c.setShippingAddress(addr); return this; }
        public CustomerEntity build() { return c; }
    }
}
