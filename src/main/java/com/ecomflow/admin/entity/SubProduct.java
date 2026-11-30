package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import com.ecomflow.admin.common.exception.BadRequestException;
import java.util.Objects;

/**
 * Lớp thực thể SubProduct theo mô hình Java OOP thuần.
 * Quản lý số lượng tồn kho của từng sản phẩm tại từng chi nhánh (Kho hàng đa kênh Omnichannel).
 */
public class SubProduct extends BaseAuditEntity {

    private SubProductId id;
    private Subsidiary subsidiary;
    private Product product;
    private Integer quantity;

    public SubProduct() {
        super();
        this.id = new SubProductId();
        this.quantity = 0;
    }

    public SubProduct(SubProductId id, Subsidiary subsidiary, Product product, Integer quantity) {
        super();
        this.id = id;
        this.subsidiary = subsidiary;
        this.product = product;
        this.quantity = quantity != null ? quantity : 0;
    }

    public SubProduct(String subsidiaryId, String productId, Subsidiary subsidiary, Product product, Integer quantity) {
        super();
        this.id = new SubProductId(subsidiaryId, productId);
        this.subsidiary = subsidiary;
        this.product = product;
        this.quantity = quantity != null ? quantity : 0;
    }

    public SubProductId getId() {
        return id;
    }

    public void setId(SubProductId id) {
        this.id = id;
    }

    public Subsidiary getSubsidiary() {
        return subsidiary;
    }

    public void setSubsidiary(Subsidiary subsidiary) {
        this.subsidiary = subsidiary;
        if (subsidiary != null && this.id != null) {
            this.id.setSubsidiaryId(subsidiary.getSubId());
        }
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
        if (product != null && this.id != null) {
            this.id.setProductId(product.getProductId());
        }
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        if (quantity != null && quantity < 0) {
            throw new BadRequestException("Số lượng tồn kho không được âm: " + quantity);
        }
        this.quantity = quantity != null ? quantity : 0;
        updateTimestamp();
    }

    /**
     * Nghiệp vụ OOP: Nhập thêm kho
     */
    public void increaseStock(int amount) {
        if (amount < 0) {
            throw new BadRequestException("Số lượng nhập kho phải lớn hơn 0");
        }
        this.quantity += amount;
        updateTimestamp();
    }

    /**
     * Nghiệp vụ OOP: Xuất kho có kiểm tra chống âm tồn kho
     */
    public void decreaseStock(int amount) {
        if (amount < 0) {
            throw new BadRequestException("Số lượng xuất kho phải lớn hơn 0");
        }
        if (this.quantity < amount) {
            throw new BadRequestException("Số lượng tồn kho (" + this.quantity + ") không đủ để xuất (" + amount + ")");
        }
        this.quantity -= amount;
        updateTimestamp();
    }

    public boolean isLowStock() {
        return this.quantity < 5;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SubProduct that = (SubProduct) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "SubProduct{" +
                "id=" + id +
                ", quantity=" + quantity +
                ", isLowStock=" + isLowStock() +
                '}';
    }
}
