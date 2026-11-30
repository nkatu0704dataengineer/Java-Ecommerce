package com.ecomflow.admin.dto.response;

/**
 * DTO dữ liệu tồn kho sản phẩm tại từng chi nhánh.
 */
public class InventoryResponse {

    private String subsidiaryId;
    private String subsidiaryName;
    private String subsidiaryCity;
    private String productId;
    private String productName;
    private Integer quantity;
    private String stockStatus; // IN_STOCK, LOW_STOCK, OUT_OF_STOCK
    private String updatedAt;

    public InventoryResponse() {
    }

    public InventoryResponse(String subsidiaryId, String subsidiaryName, String subsidiaryCity,
                             String productId, String productName, Integer quantity,
                             String stockStatus, String updatedAt) {
        this.subsidiaryId = subsidiaryId;
        this.subsidiaryName = subsidiaryName;
        this.subsidiaryCity = subsidiaryCity;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.stockStatus = stockStatus;
        this.updatedAt = updatedAt;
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

    public String getSubsidiaryCity() {
        return subsidiaryCity;
    }

    public void setSubsidiaryCity(String subsidiaryCity) {
        this.subsidiaryCity = subsidiaryCity;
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

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
