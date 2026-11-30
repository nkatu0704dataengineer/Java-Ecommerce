package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import com.ecomflow.admin.common.exception.BadRequestException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Lớp thực thể Order theo mô hình Java OOP thuần.
 * Quản lý vòng đời đơn hàng, các mặt hàng bên trong và liên kết thanh toán 1:1.
 */
public class Order extends BaseAuditEntity {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String orderId;
    private Customer customer;
    private Employee employee;
    private String orderStatus;
    private BigDecimal totalAmount;
    private BigDecimal totalShipFee;
    private String targetStreet;
    private String targetDistrict;
    private String targetCity;
    private String confirmedAt;
    private String shippedAt;
    private String estimatedDeliveryDate;
    private String deliveredAt;
    private String cancelDate;
    private List<OrderItem> items = new ArrayList<>();
    private Payment payment;

    public Order() {
        super();
        this.orderStatus = "PENDING";
        this.totalAmount = BigDecimal.ZERO;
        this.totalShipFee = BigDecimal.ZERO;
        this.items = new ArrayList<>();
    }

    public Order(String orderId, Customer customer, Employee employee, String orderStatus,
                 BigDecimal totalAmount, BigDecimal totalShipFee, String targetStreet,
                 String targetDistrict, String targetCity) {
        super();
        this.orderId = orderId;
        this.customer = customer;
        this.employee = employee;
        this.orderStatus = orderStatus != null ? orderStatus : "PENDING";
        this.totalAmount = totalAmount != null ? totalAmount : BigDecimal.ZERO;
        this.totalShipFee = totalShipFee != null ? totalShipFee : BigDecimal.ZERO;
        this.targetStreet = targetStreet;
        this.targetDistrict = targetDistrict;
        this.targetCity = targetCity;
        this.items = new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
        updateTimestamp();
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalShipFee() {
        return totalShipFee;
    }

    public void setTotalShipFee(BigDecimal totalShipFee) {
        this.totalShipFee = totalShipFee;
    }

    public String getTargetStreet() {
        return targetStreet;
    }

    public void setTargetStreet(String targetStreet) {
        this.targetStreet = targetStreet;
    }

    public String getTargetDistrict() {
        return targetDistrict;
    }

    public void setTargetDistrict(String targetDistrict) {
        this.targetDistrict = targetDistrict;
    }

    public String getTargetCity() {
        return targetCity;
    }

    public void setTargetCity(String targetCity) {
        this.targetCity = targetCity;
    }

    public String getConfirmedAt() {
        return confirmedAt;
    }

    public void setConfirmedAt(String confirmedAt) {
        this.confirmedAt = confirmedAt;
    }

    public String getShippedAt() {
        return shippedAt;
    }

    public void setShippedAt(String shippedAt) {
        this.shippedAt = shippedAt;
    }

    public String getEstimatedDeliveryDate() {
        return estimatedDeliveryDate;
    }

    public void setEstimatedDeliveryDate(String estimatedDeliveryDate) {
        this.estimatedDeliveryDate = estimatedDeliveryDate;
    }

    public String getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(String deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public String getCancelDate() {
        return cancelDate;
    }

    public void setCancelDate(String cancelDate) {
        this.cancelDate = cancelDate;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items != null ? items : new ArrayList<>();
        recalculateTotals();
    }

    public void addItem(OrderItem item) {
        if (item != null) {
            this.items.add(item);
            item.setOrder(this);
            recalculateTotals();
        }
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
        if (payment != null) {
            payment.setOrder(this);
        }
    }

    public void recalculateTotals() {
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderItem item : this.items) {
            if (item.getTotalPrice() != null) {
                sum = sum.add(item.getTotalPrice());
            }
        }
        if (this.totalShipFee != null) {
            sum = sum.add(this.totalShipFee);
        }
        this.totalAmount = sum;
        updateTimestamp();
    }

    /**
     * Nghiệp vụ OOP: Cập nhật trạng thái đơn hàng theo máy trạng thái (State Machine)
     */
    public void transitionToStatus(String newStatus) {
        if (newStatus == null || newStatus.isBlank()) {
            throw new BadRequestException("Trạng thái mới không được để trống");
        }
        String normalized = newStatus.trim().toUpperCase();
        String nowStr = LocalDateTime.now().format(TIME_FORMATTER);

        switch (normalized) {
            case "CONFIRMED":
                this.confirmedAt = nowStr;
                break;
            case "SHIPPED":
                this.shippedAt = nowStr;
                break;
            case "DELIVERED":
                this.deliveredAt = nowStr;
                if (this.payment != null) {
                    this.payment.setPaymentStatus("COMPLETED");
                    this.payment.setPaidAt(nowStr);
                }
                break;
            case "CANCELLED":
                this.cancelDate = nowStr;
                if (this.payment != null) {
                    this.payment.setPaymentStatus("REFUNDED");
                    this.payment.setRefundAt(nowStr);
                }
                break;
            case "PENDING":
                break;
            default:
                throw new BadRequestException("Trạng thái đơn hàng không hợp lệ: " + newStatus);
        }
        this.orderStatus = normalized;
        updateTimestamp();
    }

    public String getFullTargetAddress() {
        StringBuilder sb = new StringBuilder();
        if (targetStreet != null && !targetStreet.isBlank()) sb.append(targetStreet);
        if (targetDistrict != null && !targetDistrict.isBlank()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(targetDistrict);
        }
        if (targetCity != null && !targetCity.isBlank()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(targetCity);
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(orderId, order.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", status='" + orderStatus + '\'' +
                ", totalAmount=" + totalAmount +
                ", itemCount=" + (items != null ? items.size() : 0) +
                '}';
    }
}
