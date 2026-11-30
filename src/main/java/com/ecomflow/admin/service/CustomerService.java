package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.response.CartResponse;
import com.ecomflow.admin.dto.response.CustomerResponse;
import com.ecomflow.admin.entity.Cart;
import com.ecomflow.admin.entity.Customer;

import java.util.List;

/**
 * Service quản lý khách hàng và giỏ hàng theo mô hình Java OOP thuần.
 */
public interface CustomerService {
    List<CustomerResponse> getCustomers(String keyword, String rank, Boolean isActive);
    CustomerResponse toggleCustomerActive(String accId);
    CartResponse getCustomerCart(String accId);
    void addCustomer(Customer customer);
    void addCart(Cart cart);
    Customer findCustomerEntityById(String accId);
    List<Customer> getAllCustomerEntities();
}
