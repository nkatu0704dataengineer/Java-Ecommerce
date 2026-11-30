package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;

/**
 * DTO dữ liệu trả về cho từng mặt hàng trong đơn hàng.
 */
public class OrderItemResponse {

    private Integer orderItemId;
    private String productId;
    private String productName;
    private String subsidiaryId;
    private String subsidiaryName;
    private String saleId;
    private Integer quantity;
    private BigDecimal listPrice;
    private BigDecimal discountRate;
    private BigDecimal salePrice;
    private BigDecimal totalPrice;
    private BigDecimal shippingFee;

    public OrderItemResponse() {
    }

    public OrderItemResponse(Integer orderItemId, String productId, String productName,
                             String subsidiaryId, String subsidiaryName, String saleId,
                             Integer quantity, BigDecimal listPrice, BigDecimal discountRate,
                             BigDecimal salePrice, BigDecimal totalPrice, BigDecimal shippingFee) {
        this.orderItemId = orderItemId;
        this.productId = productId;
        this.productName = productName;
        this.subsidiaryId = subsidiaryId;
        this.subsidiaryName = subsidiaryName;
        this.saleId = saleId;
        this.quantity = quantity;
        this.listPrice = listPrice;
        this.discountRate = discountRate;
        this.salePrice = salePrice;
        this.totalPrice = totalPrice;
        this.shippingFee = shippingFee;
    }

    public Integer getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(Integer orderItemId) {
        this.orderItemId = orderItemId;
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

    public String getSubsidiaryId() {
        return subsidiaryId;
    }

    public void setSubsidiaryId(String subsidiaryId) {
        this.subsidiaryId = subsidiaryId;
    }

    public String getSubsidiaryName() {
        return subsidiaryName;
    }

    public void setSubsidiaryName(String subsidiaryName) {
        this.subsidiaryName = subsidiaryName;
    }

    public String getSaleId() {
        return saleId;
    }

    public void setSaleId(String saleId) {
        this.saleId = saleId;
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

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getShippingFee() {
        return shippingFee;
    }

    public void setShippingFee(BigDecimal shippingFee) {
        this.shippingFee = shippingFee;
    }
}
