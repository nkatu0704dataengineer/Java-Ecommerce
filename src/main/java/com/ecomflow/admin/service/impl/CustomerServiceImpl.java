package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.common.exception.ResourceNotFoundException;
import com.ecomflow.admin.dto.response.CartItemResponse;
import com.ecomflow.admin.dto.response.CartResponse;
import com.ecomflow.admin.dto.response.CustomerResponse;
import com.ecomflow.admin.entity.Cart;
import com.ecomflow.admin.entity.CartItem;
import com.ecomflow.admin.entity.Customer;
import com.ecomflow.admin.service.CustomerService;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Cài đặt CustomerService bằng Java Collections thuần trên bộ nhớ.
 */
public class CustomerServiceImpl implements CustomerService {

    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private final Map<String, Cart> cartsByAccId = new LinkedHashMap<>();

    public CustomerServiceImpl() {
    }

    @Override
    public List<CustomerResponse> getCustomers(String keyword, String rank, Boolean isActive) {
        return customers.values().stream()
                .filter(c -> {
                    if (keyword != null && !keyword.isBlank()) {
                        String lower = keyword.toLowerCase();
                        boolean matchName = c.getFullName() != null && c.getFullName().toLowerCase().contains(lower);
                        boolean matchEmail = c.getEmail() != null && c.getEmail().toLowerCase().contains(lower);
                        boolean matchPhone = c.getPhoneNumber() != null && c.getPhoneNumber().contains(lower);
                        boolean matchId = c.getAccId() != null && c.getAccId().toLowerCase().contains(lower);
                        if (!matchName && !matchEmail && !matchPhone && !matchId) return false;
                    }
                    if (rank != null && !rank.isBlank()) {
                        if (c.getCustomerRank() == null || !rank.equalsIgnoreCase(c.getCustomerRank())) {
                            return false;
                        }
                    }
                    if (isActive != null) {
                        if (!isActive.equals(c.getIsActive())) {
                            return false;
                        }
                    }
                    return true;
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponse toggleCustomerActive(String accId) {
        Customer customer = findCustomerEntityById(accId);
        customer.toggleActive();
        return mapToResponse(customer);
    }

    @Override
    public CartResponse getCustomerCart(String accId) {
        Customer customer = findCustomerEntityById(accId);
        Cart cart = cartsByAccId.get(accId);
        if (cart == null) {
            cart = new Cart("CART_" + accId, customer, "ACTIVE", 0, BigDecimal.ZERO);
            cartsByAccId.put(accId, cart);
        }
        return mapToCartResponse(cart);
    }

    @Override
    public void addCustomer(Customer customer) {
        if (customer != null && customer.getAccId() != null) {
            customers.put(customer.getAccId(), customer);
        }
    }

    @Override
    public void addCart(Cart cart) {
        if (cart != null && cart.getCustomer() != null && cart.getCustomer().getAccId() != null) {
            cartsByAccId.put(cart.getCustomer().getAccId(), cart);
        }
    }

    @Override
    public Customer findCustomerEntityById(String accId) {
        Customer customer = customers.get(accId);
        if (customer == null) {
            throw new ResourceNotFoundException("Không tìm thấy khách hàng với mã tài khoản: " + accId);
        }
        return customer;
    }

    @Override
    public List<Customer> getAllCustomerEntities() {
        return new ArrayList<>(customers.values());
    }

    private CustomerResponse mapToResponse(Customer c) {
        return new CustomerResponse(
                c.getAccId(),
                c.getCusId(),
                c.getFullName(),
                c.getEmail(),
                c.getPhoneNumber(),
                c.getCity(),
                c.getDistrict(),
                c.getCustomerRank(),
                c.getIsActive(),
                c.getAccountAgeDays(),
                c.getCreatedAt()
        );
    }

    private CartResponse mapToCartResponse(Cart cart) {
        List<CartItemResponse> itemResponses = new ArrayList<>();
        if (cart.getItems() != null) {
            for (CartItem item : cart.getItems()) {
                itemResponses.add(new CartItemResponse(
                        item.getId() != null ? item.getId().getItemSequence() : 1,
                        item.getProduct() != null ? item.getProduct().getProductId() : null,
                        item.getProduct() != null ? item.getProduct().getProductName() : null,
                        item.getQuantity(),
                        item.getListPrice(),
                        item.getItemTotalAmount(),
                        item.getAddedAt()
                ));
            }
        }

        return new CartResponse(
                cart.getCartId(),
                cart.getCustomer() != null ? cart.getCustomer().getAccId() : null,
                cart.getCustomer() != null ? cart.getCustomer().getFullName() : null,
                cart.getCartStatus(),
                cart.getTotalItems(),
                cart.getTotalAmount(),
                itemResponses
        );
    }
}
