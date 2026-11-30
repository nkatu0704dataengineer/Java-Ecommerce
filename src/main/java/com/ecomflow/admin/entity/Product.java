package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Lớp thực thể Product theo mô hình Java OOP thuần.
 * Quản lý thông tin chi tiết sản phẩm, danh mục, thương hiệu và thông số logistics.
 */
public class Product extends BaseAuditEntity {

    private String productId;
    private String productVersion;
    private Brand brand;
    private Category category;
    private String productName;
    private String productDescription;
    private String productStatus;
    private BigDecimal productRating;
    private Integer reviewCount;
    private BigDecimal productListprice;
    private Double productWeightG;
    private Double productLengthCm;
    private Double productHeightCm;
    private Double productWidthCm;
    private Double productVolumeCm3;
    private Double productDensityGCm3;
    private String productPhotosLink;
    private Integer productPhotosQty;
    private ProductScore score;

    public Product() {
        super();
        this.productStatus = "ACTIVE";
        this.productRating = new BigDecimal("5.0");
        this.reviewCount = 0;
        this.productListprice = BigDecimal.ZERO;
    }

    public Product(String productId, String productName, Category category, Brand brand, BigDecimal productListprice) {
        super();
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.brand = brand;
        this.productListprice = productListprice != null ? productListprice : BigDecimal.ZERO;
        this.productStatus = "ACTIVE";
        this.productRating = new BigDecimal("5.0");
        this.reviewCount = 0;
        this.score = new ProductScore(productId, this, 0, new BigDecimal("5.0"));
    }

    public Product(String productId, String productVersion, Brand brand, Category category,
                   String productName, String productDescription, String productStatus,
                   BigDecimal productRating, Integer reviewCount, BigDecimal productListprice,
                   Double productWeightG, Double productLengthCm, Double productHeightCm,
                   Double productWidthCm, Double productVolumeCm3, Double productDensityGCm3,
                   String productPhotosLink, Integer productPhotosQty, ProductScore score) {
        super();
        this.productId = productId;
        this.productVersion = productVersion;
        this.brand = brand;
        this.category = category;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productStatus = productStatus != null ? productStatus : "ACTIVE";
        this.productRating = productRating != null ? productRating : new BigDecimal("5.0");
        this.reviewCount = reviewCount != null ? reviewCount : 0;
        this.productListprice = productListprice != null ? productListprice : BigDecimal.ZERO;
        this.productWeightG = productWeightG;
        this.productLengthCm = productLengthCm;
        this.productHeightCm = productHeightCm;
        this.productWidthCm = productWidthCm;
        this.productVolumeCm3 = productVolumeCm3;
        this.productDensityGCm3 = productDensityGCm3;
        this.productPhotosLink = productPhotosLink;
        this.productPhotosQty = productPhotosQty;
        this.score = score;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductVersion() {
        return productVersion;
    }

    public void setProductVersion(String productVersion) {
        this.productVersion = productVersion;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(String productStatus) {
        this.productStatus = productStatus;
    }

    public BigDecimal getProductRating() {
        return productRating;
    }

    public void setProductRating(BigDecimal productRating) {
        this.productRating = productRating;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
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

    public Double getProductLengthCm() {
        return productLengthCm;
    }

    public void setProductLengthCm(Double productLengthCm) {
        this.productLengthCm = productLengthCm;
    }

    public Double getProductHeightCm() {
        return productHeightCm;
    }

    public void setProductHeightCm(Double productHeightCm) {
        this.productHeightCm = productHeightCm;
    }

    public Double getProductWidthCm() {
        return productWidthCm;
    }

    public void setProductWidthCm(Double productWidthCm) {
        this.productWidthCm = productWidthCm;
    }

    public Double getProductVolumeCm3() {
        return productVolumeCm3;
    }

    public void setProductVolumeCm3(Double productVolumeCm3) {
        this.productVolumeCm3 = productVolumeCm3;
    }

    public Double getProductDensityGCm3() {
        return productDensityGCm3;
    }

    public void setProductDensityGCm3(Double productDensityGCm3) {
        this.productDensityGCm3 = productDensityGCm3;
    }

    public String getProductPhotosLink() {
        return productPhotosLink;
    }

    public void setProductPhotosLink(String productPhotosLink) {
        this.productPhotosLink = productPhotosLink;
    }

    public Integer getProductPhotosQty() {
        return productPhotosQty;
    }

    public void setProductPhotosQty(Integer productPhotosQty) {
        this.productPhotosQty = productPhotosQty;
    }

    public ProductScore getScore() {
        return score;
    }

    public void setScore(ProductScore score) {
        this.score = score;
        if (score != null) {
            score.setProduct(this);
            score.setProductId(this.productId);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(productId, product.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", productName='" + productName + '\'' +
                ", listPrice=" + productListprice +
                ", status='" + productStatus + '\'' +
                '}';
    }
}
