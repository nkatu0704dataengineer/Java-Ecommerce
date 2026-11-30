package com.ecomflow.admin.dto.request;

/**
 * DTO yêu cầu điều chỉnh tồn kho (nhập kho IN hoặc xuất kho OUT).
 */
public class StockAdjustmentRequest {

    private String subsidiaryId;
    private String productId;
    private String adjustType; // IN hoặc OUT
    private Integer changeQuantity;

    public StockAdjustmentRequest() {
    }

    public StockAdjustmentRequest(String subsidiaryId, String productId, String adjustType, Integer changeQuantity) {
        this.subsidiaryId = subsidiaryId;
        this.productId = productId;
        this.adjustType = adjustType;
        this.changeQuantity = changeQuantity;
    }

    public String getSubsidiaryId() {
        return subsidiaryId;
    }

    public void setSubsidiaryId(String subsidiaryId) {
        this.subsidiaryId = subsidiaryId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getAdjustType() {
        return adjustType;
    }

    public void setAdjustType(String adjustType) {
        this.adjustType = adjustType;
    }

    public Integer getChangeQuantity() {
        return changeQuantity;
    }

    public void setChangeQuantity(Integer changeQuantity) {
        this.changeQuantity = changeQuantity;
    }
}
