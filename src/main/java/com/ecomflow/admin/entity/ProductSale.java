package com.ecomflow.admin.entity;

import com.ecomflow.admin.common.BaseAuditEntity;
import java.util.Objects;

/**
 * Lớp thực thể ProductSale theo mô hình Java OOP thuần.
 * Đại diện cho quan hệ sản phẩm tham gia chương trình khuyến mãi.
 */
public class ProductSale extends BaseAuditEntity {

    private ProductSaleId id;
    private Product product;
    private ProgramSale programSale;

    public ProductSale() {
        super();
        this.id = new ProductSaleId();
    }

    public ProductSale(ProductSaleId id, Product product, ProgramSale programSale) {
        super();
        this.id = id;
        this.product = product;
        this.programSale = programSale;
    }

    public ProductSale(String productId, String saleId, Product product, ProgramSale programSale) {
        super();
        this.id = new ProductSaleId(productId, saleId);
        this.product = product;
        this.programSale = programSale;
    }

    public ProductSaleId getId() {
        return id;
    }

    public void setId(ProductSaleId id) {
        this.id = id;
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

    public ProgramSale getProgramSale() {
        return programSale;
    }

    public void setProgramSale(ProgramSale programSale) {
        this.programSale = programSale;
        if (programSale != null && this.id != null) {
            this.id.setSaleId(programSale.getSaleId());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductSale that = (ProductSale) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "ProductSale{" +
                "id=" + id +
                ", product=" + (product != null ? product.getProductName() : null) +
                ", programSale=" + (programSale != null ? programSale.getSaleName() : null) +
                '}';
    }
}
