package tn.esprit.spring.user.dto;

public class OrderEventDTO {

    private Long orderId;
    private String reference;
    private Long userId;
    private Double totalAmount;
    private String status;

    public OrderEventDTO() {
    }

    public OrderEventDTO(Long orderId, String reference, Long userId, Double totalAmount, String status) {
        this.orderId = orderId;
        this.reference = reference;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}