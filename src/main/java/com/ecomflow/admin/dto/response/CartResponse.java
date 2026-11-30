package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO dữ liệu trả về cho giỏ hàng.
 */
public class CartResponse {

    private String cartId;
    private String customerId;
    private String customerName;
    private String cartStatus;
    private Integer totalItems;
    private BigDecimal totalAmount;
    private List<CartItemResponse> items = new ArrayList<>();

    public CartResponse() {
    }

    public CartResponse(String cartId, String customerId, String customerName, String cartStatus,
                        Integer totalItems, BigDecimal totalAmount, List<CartItemResponse> items) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.cartStatus = cartStatus;
        this.totalItems = totalItems;
        this.totalAmount = totalAmount;
        this.items = items != null ? items : new ArrayList<>();
    }

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = cartId;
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

    public String getCartStatus() {
        return cartStatus;
    }

    public void setCartStatus(String cartStatus) {
        this.cartStatus = cartStatus;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<CartItemResponse> getItems() {
        return items;
    }

    public void setItems(List<CartItemResponse> items) {
        this.items = items;
    }
}
