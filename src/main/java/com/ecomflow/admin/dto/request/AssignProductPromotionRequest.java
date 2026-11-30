package com.ecomflow.admin.dto.request;

/**
 * DTO yêu cầu gán sản phẩm vào chương trình khuyến mãi.
 */
public class AssignProductPromotionRequest {

    private String saleId;
    private String productId;

    public AssignProductPromotionRequest() {
    }

    public AssignProductPromotionRequest(String saleId, String productId) {
        this.saleId = saleId;
        this.productId = productId;
    }

    public String getSaleId() {
        return saleId;
    }

    public void setSaleId(String saleId) {
        this.saleId = saleId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }
}
