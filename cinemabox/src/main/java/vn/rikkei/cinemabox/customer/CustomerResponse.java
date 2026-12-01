package vn.rikkei.cinemabox.customer;

import java.time.LocalDateTime;

public class CustomerResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String memberLevel;
    private LocalDateTime createdAt;

    public CustomerResponse(Long id, String fullName, String email, String phone,
                            String memberLevel, LocalDateTime createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.memberLevel = memberLevel;
        this.createdAt = createdAt;
    }

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getMemberLevel(),
                customer.getCreatedAt());
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getMemberLevel() { return memberLevel; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
