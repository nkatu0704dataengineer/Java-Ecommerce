package com.ecomflow.admin.dto.response;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * DTO dữ liệu tổng hợp KPI cho Executive Dashboard.
 */
public class DashboardKpiResponse {

    private BigDecimal totalRevenue;
    private Long totalOrders;
    private Long activeCustomers;
    private Long lowStockCount;
    private Map<String, Long> sentimentDistribution = new HashMap<>();
    private Map<String, Long> paymentMethodDistribution = new HashMap<>();

    public DashboardKpiResponse() {
        this.totalRevenue = BigDecimal.ZERO;
        this.totalOrders = 0L;
        this.activeCustomers = 0L;
        this.lowStockCount = 0L;
    }

    public DashboardKpiResponse(BigDecimal totalRevenue, Long totalOrders, Long activeCustomers,
                                Long lowStockCount, Map<String, Long> sentimentDistribution,
                                Map<String, Long> paymentMethodDistribution) {
        this.totalRevenue = totalRevenue != null ? totalRevenue : BigDecimal.ZERO;
        this.totalOrders = totalOrders != null ? totalOrders : 0L;
        this.activeCustomers = activeCustomers != null ? activeCustomers : 0L;
        this.lowStockCount = lowStockCount != null ? lowStockCount : 0L;
        this.sentimentDistribution = sentimentDistribution != null ? sentimentDistribution : new HashMap<>();
        this.paymentMethodDistribution = paymentMethodDistribution != null ? paymentMethodDistribution : new HashMap<>();
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public Long getActiveCustomers() {
        return activeCustomers;
    }

    public void setActiveCustomers(Long activeCustomers) {
        this.activeCustomers = activeCustomers;
    }

    public Long getLowStockCount() {
        return lowStockCount;
    }

    public void setLowStockCount(Long lowStockCount) {
        this.lowStockCount = lowStockCount;
    }

    public Map<String, Long> getSentimentDistribution() {
        return sentimentDistribution;
    }

    public void setSentimentDistribution(Map<String, Long> sentimentDistribution) {
        this.sentimentDistribution = sentimentDistribution;
    }

    public Map<String, Long> getPaymentMethodDistribution() {
        return paymentMethodDistribution;
    }

    public void setPaymentMethodDistribution(Map<String, Long> paymentMethodDistribution) {
        this.paymentMethodDistribution = paymentMethodDistribution;
    }
}
