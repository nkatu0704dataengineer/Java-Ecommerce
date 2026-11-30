package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO dữ liệu trả về cho đơn hàng.
 */
public class OrderResponse {

    private String orderId;
    private String customerId;
    private String customerName;
    private String employeeId;
    private String employeeName;
    private String orderStatus;
    private BigDecimal totalAmount;
    private BigDecimal totalShipFee;
    private String targetAddress;
    private String targetCity;
    private String createdAt;
    private String deliveredAt;
    private PaymentResponse payment;
    private List<OrderItemResponse> items = new ArrayList<>();

    public OrderResponse() {
    }

    public OrderResponse(String orderId, String customerId, String customerName, String employeeId,
                         String employeeName, String orderStatus, BigDecimal totalAmount,
                         BigDecimal totalShipFee, String targetAddress, String targetCity,
                         String createdAt, String deliveredAt, PaymentResponse payment,
                         List<OrderItemResponse> items) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.orderStatus = orderStatus;
        this.totalAmount = totalAmount;
        this.totalShipFee = totalShipFee;
        this.targetAddress = targetAddress;
        this.targetCity = targetCity;
        this.createdAt = createdAt;
        this.deliveredAt = deliveredAt;
        this.payment = payment;
        this.items = items != null ? items : new ArrayList<>();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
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

    public String getTargetAddress() {
        return targetAddress;
    }

    public void setTargetAddress(String targetAddress) {
        this.targetAddress = targetAddress;
    }

    public String getTargetCity() {
        return targetCity;
    }

    public void setTargetCity(String targetCity) {
        this.targetCity = targetCity;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(String deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public PaymentResponse getPayment() {
        return payment;
    }

    public void setPayment(PaymentResponse payment) {
        this.payment = payment;
    }

    public List<OrderItemResponse> getItems() {
        return items;
    }

    public void setItems(List<OrderItemResponse> items) {
        this.items = items;
    }
}
