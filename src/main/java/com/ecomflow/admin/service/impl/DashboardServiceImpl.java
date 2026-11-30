package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.dto.response.DashboardKpiResponse;
import com.ecomflow.admin.dto.response.OrderResponse;
import com.ecomflow.admin.entity.Customer;
import com.ecomflow.admin.entity.Order;
import com.ecomflow.admin.entity.Payment;
import com.ecomflow.admin.entity.Review;
import com.ecomflow.admin.service.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Cài đặt DashboardService bằng Java Collections thuần trên bộ nhớ.
 * Tính toán trực tiếp 4 chỉ số KPI và phân bổ biểu đồ từ các Service thành phần.
 */
public class DashboardServiceImpl implements DashboardService {

    private OrderService orderService;
    private CustomerService customerService;
    private InventoryService inventoryService;
    private ReviewAndStaffService reviewAndStaffService;

    public DashboardServiceImpl() {
    }

    public DashboardServiceImpl(OrderService orderService, CustomerService customerService,
                                InventoryService inventoryService, ReviewAndStaffService reviewAndStaffService) {
        this.orderService = orderService;
        this.customerService = customerService;
        this.inventoryService = inventoryService;
        this.reviewAndStaffService = reviewAndStaffService;
    }

    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    public void setCustomerService(CustomerService customerService) {
        this.customerService = customerService;
    }

    public void setInventoryService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public void setReviewAndStaffService(ReviewAndStaffService reviewAndStaffService) {
        this.reviewAndStaffService = reviewAndStaffService;
    }

    @Override
    public DashboardKpiResponse getExecutiveKpis() {
        BigDecimal totalRevenue = BigDecimal.ZERO;
        long totalOrders = 0L;
        long activeCustomers = 0L;
        long lowStockCount = 0L;

        Map<String, Long> sentimentMap = new HashMap<>();
        sentimentMap.put("POSITIVE", 0L);
        sentimentMap.put("NEUTRAL", 0L);
        sentimentMap.put("NEGATIVE", 0L);

        Map<String, Long> paymentMap = new HashMap<>();

        if (orderService != null) {
            List<Order> orders = orderService.getAllOrderEntities();
            totalOrders = orders.size();
            for (Order o : orders) {
                if (o.getTotalAmount() != null) {
                    totalRevenue = totalRevenue.add(o.getTotalAmount());
                }
                if (o.getPayment() != null && o.getPayment().getPaymentMethod() != null) {
                    String method = o.getPayment().getPaymentMethod();
                    paymentMap.put(method, paymentMap.getOrDefault(method, 0L) + 1L);
                }
            }
        }

        if (customerService != null) {
            List<Customer> customers = customerService.getAllCustomerEntities();
            activeCustomers = customers.stream().filter(c -> Boolean.TRUE.equals(c.getIsActive())).count();
        }

        if (inventoryService != null) {
            lowStockCount = inventoryService.countLowStock();
        }

        if (reviewAndStaffService != null) {
            List<Review> reviews = reviewAndStaffService.getAllReviewEntities();
            for (Review r : reviews) {
                String sentiment = r.getReviewSentiment() != null ? r.getReviewSentiment() : "POSITIVE";
                sentimentMap.put(sentiment, sentimentMap.getOrDefault(sentiment, 0L) + 1L);
            }
        }

        return new DashboardKpiResponse(
                totalRevenue,
                totalOrders,
                activeCustomers,
                lowStockCount,
                sentimentMap,
                paymentMap
        );
    }
}
