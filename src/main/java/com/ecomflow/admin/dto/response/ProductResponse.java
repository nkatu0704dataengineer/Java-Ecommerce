package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;

/**
 * DTO dữ liệu trả về cho sản phẩm.
 */
public class ProductResponse {

    private String productId;
    private String productName;
    private String productVersion;
    private String categoryId;
    private String categoryName;
    private String brandId;
    private String brandName;
    private BigDecimal productListprice;
    private BigDecimal avgRating;
    private Integer reviewCount;
    private String productStatus;
    private Double productWeightG;
    private String productDescription;
    private String productPhotosLink;

    public ProductResponse() {
    }

    public ProductResponse(String productId, String productName, String productVersion,
                           String categoryId, String categoryName, String brandId, String brandName,
                           BigDecimal productListprice, BigDecimal avgRating, Integer reviewCount,
                           String productStatus, Double productWeightG, String productDescription,
                           String productPhotosLink) {
        this.productId = productId;
        this.productName = productName;
        this.productVersion = productVersion;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.brandId = brandId;
        this.brandName = brandName;
        this.productListprice = productListprice;
        this.avgRating = avgRating;
        this.reviewCount = reviewCount;
        this.productStatus = productStatus;
        this.productWeightG = productWeightG;
        this.productDescription = productDescription;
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

    public String getProductVersion() {
        return productVersion;
    }

    public void setProductVersion(String productVersion) {
        this.productVersion = productVersion;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getBrandId() {
        return brandId;
    }

    public void setBrandId(String brandId) {
        this.brandId = brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public BigDecimal getProductListprice() {
        return productListprice;
    }

    public void setProductListprice(BigDecimal productListprice) {
        this.productListprice = productListprice;
    }

    public BigDecimal getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(BigDecimal avgRating) {
        this.avgRating = avgRating;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
    }

    public String getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(String productStatus) {
        this.productStatus = productStatus;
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

    public String getProductPhotosLink() {
        return productPhotosLink;
    }

    public void setProductPhotosLink(String productPhotosLink) {
        this.productPhotosLink = productPhotosLink;
    }
}
