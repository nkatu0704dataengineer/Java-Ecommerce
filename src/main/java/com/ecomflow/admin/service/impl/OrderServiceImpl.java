package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.common.exception.ResourceNotFoundException;
import com.ecomflow.admin.dto.response.OrderItemResponse;
import com.ecomflow.admin.dto.response.OrderResponse;
import com.ecomflow.admin.dto.response.PaymentResponse;
import com.ecomflow.admin.entity.Order;
import com.ecomflow.admin.entity.OrderItem;
import com.ecomflow.admin.entity.Payment;
import com.ecomflow.admin.service.OrderService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Cài đặt OrderService bằng Java Collections thuần trên bộ nhớ.
 */
public class OrderServiceImpl implements OrderService {

    private final Map<String, Order> orders = new LinkedHashMap<>();

    public OrderServiceImpl() {
    }

    @Override
    public List<OrderResponse> getOrders(String status, String keyword) {
        return orders.values().stream()
                .filter(o -> {
                    if (status != null && !status.isBlank()) {
                        if (o.getOrderStatus() == null || !status.equalsIgnoreCase(o.getOrderStatus())) {
                            return false;
                        }
                    }
                    if (keyword != null && !keyword.isBlank()) {
                        String lowerKw = keyword.toLowerCase();
                        boolean matchId = o.getOrderId() != null && o.getOrderId().toLowerCase().contains(lowerKw);
                        boolean matchCus = o.getCustomer() != null && o.getCustomer().getFullName().toLowerCase().contains(lowerKw);
                        boolean matchCity = o.getTargetCity() != null && o.getTargetCity().toLowerCase().contains(lowerKw);
                        if (!matchId && !matchCus && !matchCity) return false;
                    }
                    return true;
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderDetail(String orderId) {
        Order order = findOrderEntityById(orderId);
        return mapToResponse(order);
    }

    @Override
    public OrderResponse updateOrderStatus(String orderId, String newStatus) {
        Order order = findOrderEntityById(orderId);
        order.transitionToStatus(newStatus);
        return mapToResponse(order);
    }

    @Override
    public void addOrder(Order order) {
        if (order != null && order.getOrderId() != null) {
            orders.put(order.getOrderId(), order);
        }
    }

    @Override
    public Order findOrderEntityById(String orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new ResourceNotFoundException("Không tìm thấy đơn hàng với mã: " + orderId);
        }
        return order;
    }

    @Override
    public List<Order> getAllOrderEntities() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public long countOrders() {
        return orders.size();
    }

    private OrderResponse mapToResponse(Order o) {
        PaymentResponse paymentResp = null;
        if (o.getPayment() != null) {
            Payment p = o.getPayment();
            paymentResp = new PaymentResponse(
                    p.getPaymentId(),
                    o.getOrderId(),
                    p.getPaymentMethod(),
                    p.getPaymentStatus(),
                    p.getPaymentAmount(),
                    p.getPaidAt(),
                    p.getRefundAt()
            );
        }

        List<OrderItemResponse> itemResponses = new ArrayList<>();
        if (o.getItems() != null) {
            for (OrderItem item : o.getItems()) {
                itemResponses.add(new OrderItemResponse(
                        item.getId() != null ? item.getId().getOrderItemId() : 1,
                        item.getProduct() != null ? item.getProduct().getProductId() : null,
                        item.getProduct() != null ? item.getProduct().getProductName() : null,
                        item.getSubsidiary() != null ? item.getSubsidiary().getSubId() : null,
                        item.getSubsidiary() != null ? item.getSubsidiary().getSubName() : null,
                        item.getProgramSale() != null ? item.getProgramSale().getSaleId() : null,
                        item.getQuantity(),
                        item.getListPrice(),
                        item.getDiscountRate(),
                        item.getSalePrice(),
                        item.getTotalPrice(),
                        item.getShippingFee()
                ));
            }
        }

        return new OrderResponse(
                o.getOrderId(),
                o.getCustomer() != null ? o.getCustomer().getAccId() : null,
                o.getCustomer() != null ? o.getCustomer().getFullName() : null,
                o.getEmployee() != null ? o.getEmployee().getEmployeeId() : null,
                o.getEmployee() != null ? o.getEmployee().getFullName() : null,
                o.getOrderStatus(),
                o.getTotalAmount(),
                o.getTotalShipFee(),
                o.getFullTargetAddress(),
                o.getTargetCity(),
                o.getCreatedAt(),
                o.getDeliveredAt(),
                paymentResp,
                itemResponses
        );
    }
}
