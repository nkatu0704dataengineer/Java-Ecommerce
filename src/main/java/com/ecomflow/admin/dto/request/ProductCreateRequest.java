package com.ecomflow.admin.dto.request;

import java.math.BigDecimal;

/**
 * DTO yêu cầu tạo mới sản phẩm.
 */
public class ProductCreateRequest {

    private String productId;
    private String productName;
    private String categoryId;
    private String brandId;
    private BigDecimal productListprice;
    private Double productWeightG;
    private String productDescription;
    private String productVersion;
    private String productPhotosLink;

    public ProductCreateRequest() {
    }

    public ProductCreateRequest(String productId, String productName, String categoryId,
                                String brandId, BigDecimal productListprice) {
        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.productListprice = productListprice;
    }

    public ProductCreateRequest(String productId, String productName, String categoryId,
                                String brandId, BigDecimal productListprice, Double productWeightG,
                                String productDescription, String productVersion, String productPhotosLink) {
        this.productId = productId;
        this.productName = productName;
        this.categoryId = categoryId;
        this.brandId = brandId;
        this.productListprice = productListprice;
        this.productWeightG = productWeightG;
        this.productDescription = productDescription;
        this.productVersion = productVersion;
        this.productPhotosLink = productPhotosLink;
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

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public BigDecimal getProductListprice() {
        return productListprice;
    }

    public void setProductListprice(BigDecimal productListprice) {
        this.productListprice = productListprice;
    }

    public Double getProductWeightG() {
        return productWeightG;
    }

    public void setProductWeightG(Double productWeightG) {
        this.productWeightG = productWeightG;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductVersion() {
        return productVersion;
    }

    public void setProductVersion(String productVersion) {
        this.productVersion = productVersion;
    }

    public String getProductPhotosLink() {
        return productPhotosLink;
    }

    public void setProductPhotosLink(String productPhotosLink) {
        this.productPhotosLink = productPhotosLink;
    }
}
