package com.ecomflow.admin.entity;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Lớp thực thể ProductScore theo mô hình Java OOP thuần.
 * Quản lý điểm đánh giá sao trung bình và số lượng review của sản phẩm (Quan hệ 1:1 với Product).
 */
public class ProductScore {

    private String productId;
    private Product product;
    private Integer reviewCount;
    private BigDecimal avgRating;

    public ProductScore() {
        this.reviewCount = 0;
        this.avgRating = new BigDecimal("5.0");
    }

    public ProductScore(String productId, Integer reviewCount, BigDecimal avgRating) {
        this.productId = productId;
        this.reviewCount = reviewCount;
        this.avgRating = avgRating;
    }

    public ProductScore(String productId, Product product, Integer reviewCount, BigDecimal avgRating) {
        this.productId = productId;
        this.product = product;
        this.reviewCount = reviewCount;
        this.avgRating = avgRating;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(Integer reviewCount) {
        this.reviewCount = reviewCount;
    }

    public BigDecimal getAvgRating() {
        return avgRating;
    }

    public void setAvgRating(BigDecimal avgRating) {
        this.avgRating = avgRating;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductScore that = (ProductScore) o;
        return Objects.equals(productId, that.productId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }

    @Override
    public String toString() {
        return "ProductScore{" +
                "productId='" + productId + '\'' +
                ", reviewCount=" + reviewCount +
                ", avgRating=" + avgRating +
                '}';
    }
}
