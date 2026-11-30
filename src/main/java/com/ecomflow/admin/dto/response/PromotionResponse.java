package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO dữ liệu trả về cho chương trình khuyến mãi.
 */
public class PromotionResponse {

    private String saleId;
    private String saleName;
    private BigDecimal discountValue;
    private BigDecimal minOrderValue;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // ACTIVE, SCHEDULED, EXPIRED
    private Integer assignedProductsCount;

    public PromotionResponse() {
    }

    public PromotionResponse(String saleId, String saleName, BigDecimal discountValue,
                             BigDecimal minOrderValue, LocalDate startDate, LocalDate endDate,
                             String status, Integer assignedProductsCount) {
        this.saleId = saleId;
        this.saleName = saleName;
        this.discountValue = discountValue;
        this.minOrderValue = minOrderValue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.assignedProductsCount = assignedProductsCount;
    }

    public String getSaleId() {
        return saleId;
    }

    public void setSaleId(String saleId) {
        this.saleId = saleId;
    }

    public String getSaleName() {
        return saleName;
    }

    public void setSaleName(String saleName) {
        this.saleName = saleName;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
    }

    public BigDecimal getMinOrderValue() {
        return minOrderValue;
    }

    public void setMinOrderValue(BigDecimal minOrderValue) {
        this.minOrderValue = minOrderValue;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getAssignedProductsCount() {
        return assignedProductsCount;
    }

    public void setAssignedProductsCount(Integer assignedProductsCount) {
        this.assignedProductsCount = assignedProductsCount;
    }
}
