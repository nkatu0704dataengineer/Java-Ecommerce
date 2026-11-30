package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;

/**
 * DTO dữ liệu món hàng trong giỏ hàng.
 */
public class CartItemResponse {

    private Integer itemSequence;
    private String productId;
    private String productName;
    private Integer quantity;
    private BigDecimal listPrice;
    private BigDecimal itemTotalAmount;
    private String addedAt;

    public CartItemResponse() {
    }

    public CartItemResponse(Integer itemSequence, String productId, String productName,
                            Integer quantity, BigDecimal listPrice, BigDecimal itemTotalAmount, String addedAt) {
        this.itemSequence = itemSequence;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.listPrice = listPrice;
        this.itemTotalAmount = itemTotalAmount;
        this.addedAt = addedAt;
    }

    public Integer getItemSequence() {
        return itemSequence;
    }

    public void setItemSequence(Integer itemSequence) {
        this.itemSequence = itemSequence;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getListPrice() {
        return listPrice;
    }

    public void setListPrice(BigDecimal listPrice) {
        this.listPrice = listPrice;
    }

    public BigDecimal getItemTotalAmount() {
        return itemTotalAmount;
    }

    public void setItemTotalAmount(BigDecimal itemTotalAmount) {
        this.itemTotalAmount = itemTotalAmount;
    }

    public String getAddedAt() {
        return addedAt;
    }

    public void setAddedAt(String addedAt) {
        this.addedAt = addedAt;
    }
}
