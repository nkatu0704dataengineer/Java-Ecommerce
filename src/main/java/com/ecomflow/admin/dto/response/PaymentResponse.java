package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;

/**
 * DTO dữ liệu trả về cho giao dịch thanh toán.
 */
public class PaymentResponse {

    private String paymentId;
    private String orderId;
    private String paymentMethod;
    private String paymentStatus;
    private BigDecimal paymentAmount;
    private String paidAt;
    private String refundAt;

    public PaymentResponse() {
    }

    public PaymentResponse(String paymentId, String orderId, String paymentMethod, String paymentStatus,
                           BigDecimal paymentAmount, String paidAt, String refundAt) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.paymentAmount = paymentAmount;
        this.paidAt = paidAt;
        this.refundAt = refundAt;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(String paidAt) {
        this.paidAt = paidAt;
    }

    public String getRefundAt() {
        return refundAt;
    }

    public void setRefundAt(String refundAt) {
        this.refundAt = refundAt;
    }
}
