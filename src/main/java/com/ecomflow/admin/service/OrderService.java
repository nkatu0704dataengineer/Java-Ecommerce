package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.response.OrderResponse;
import com.ecomflow.admin.entity.Order;

import java.util.List;

/**
 * Service quản lý đơn hàng và đối soát thanh toán theo mô hình Java OOP thuần.
 */
public interface OrderService {
    List<OrderResponse> getOrders(String status, String keyword);
    OrderResponse getOrderDetail(String orderId);
    OrderResponse updateOrderStatus(String orderId, String newStatus);
    void addOrder(Order order);
    Order findOrderEntityById(String orderId);
    List<Order> getAllOrderEntities();
    long countOrders();
}
