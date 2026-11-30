package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * Lớp thực thể OrderItem theo mô hình Java OOP thuần.
 * Quản lý từng món hàng được bán ra trong một đơn hàng.
 */
public class OrderItem extends BaseAuditEntity {

    private OrderItemId id;
    private Order order;
    private Product product;
    private Subsidiary subsidiary;
    private ProgramSale programSale;
    private Integer quantity;
    private BigDecimal listPrice;
    private BigDecimal discountRate;
    private BigDecimal salePrice;
    private BigDecimal totalPrice;
    private Double itemTotalWeightG;
    private Double shippingDistanceKm;
    private BigDecimal shippingFee;

    public OrderItem() {
        super();
        this.id = new OrderItemId();
        this.quantity = 1;
        this.listPrice = BigDecimal.ZERO;
        this.discountRate = BigDecimal.ZERO;
        this.salePrice = BigDecimal.ZERO;
        this.totalPrice = BigDecimal.ZERO;
        this.shippingFee = BigDecimal.ZERO;
    }

    public OrderItem(OrderItemId id, Order order, Product product, Subsidiary subsidiary,
                     ProgramSale programSale, Integer quantity, BigDecimal listPrice,
                     BigDecimal discountRate, BigDecimal salePrice, BigDecimal totalPrice,
                     Double itemTotalWeightG, Double shippingDistanceKm, BigDecimal shippingFee) {
        super();
        this.id = id;
        this.order = order;
        this.product = product;
        this.subsidiary = subsidiary;
        this.programSale = programSale;
        this.quantity = quantity != null ? quantity : 1;
        this.listPrice = listPrice != null ? listPrice : BigDecimal.ZERO;
        this.discountRate = discountRate != null ? discountRate : BigDecimal.ZERO;
        this.salePrice = salePrice != null ? salePrice : BigDecimal.ZERO;
        this.totalPrice = totalPrice != null ? totalPrice : BigDecimal.ZERO;
        this.itemTotalWeightG = itemTotalWeightG;
        this.shippingDistanceKm = shippingDistanceKm;
        this.shippingFee = shippingFee != null ? shippingFee : BigDecimal.ZERO;
    }

    public OrderItem(String orderId, Integer orderItemId, Order order, Product product,
                     Subsidiary subsidiary, Integer quantity, BigDecimal listPrice,
                     BigDecimal salePrice, BigDecimal totalPrice) {
        super();
        this.id = new OrderItemId(orderId, orderItemId);
        this.order = order;
        this.product = product;
        this.subsidiary = subsidiary;
        this.quantity = quantity != null ? quantity : 1;
        this.listPrice = listPrice != null ? listPrice : BigDecimal.ZERO;
        this.discountRate = BigDecimal.ZERO;
        this.salePrice = salePrice != null ? salePrice : this.listPrice;
        this.totalPrice = totalPrice != null ? totalPrice : this.salePrice.multiply(BigDecimal.valueOf(this.quantity));
        this.shippingFee = BigDecimal.ZERO;
    }

    public OrderItemId getId() {
        return id;
    }

    public void setId(OrderItemId id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
        if (order != null && this.id != null) {
            this.id.setOrderId(order.getOrderId());
        }
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Subsidiary getSubsidiary() {
        return subsidiary;
    }

    public void setSubsidiary(Subsidiary subsidiary) {
        this.subsidiary = subsidiary;
    }

    public ProgramSale getProgramSale() {
        return programSale;
    }

    public void setProgramSale(ProgramSale programSale) {
        this.programSale = programSale;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
        recalculateTotal();
    }

    public BigDecimal getListPrice() {
        return listPrice;
    }

    public void setListPrice(BigDecimal listPrice) {
        this.listPrice = listPrice;
        recalculateTotal();
    }

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
        recalculateTotal();
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
        recalculateTotal();
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Double getItemTotalWeightG() {
        return itemTotalWeightG;
    }

    public void setItemTotalWeightG(Double itemTotalWeightG) {
        this.itemTotalWeightG = itemTotalWeightG;
    }

    public Double getShippingDistanceKm() {
        return shippingDistanceKm;
    }

    public void setShippingDistanceKm(Double shippingDistanceKm) {
        this.shippingDistanceKm = shippingDistanceKm;
    }

    public BigDecimal getShippingFee() {
        return shippingFee;
    }

    public void setShippingFee(BigDecimal shippingFee) {
        this.shippingFee = shippingFee;
    }

    public void recalculateTotal() {
        if (this.salePrice != null && this.quantity != null) {
            this.totalPrice = this.salePrice.multiply(BigDecimal.valueOf(this.quantity));
        }
        updateTimestamp();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return Objects.equals(id, orderItem.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "id=" + id +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                '}';
    }
}
