package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.request.ProductCreateRequest;
import com.ecomflow.admin.dto.response.ProductResponse;
import com.ecomflow.admin.entity.Brand;
import com.ecomflow.admin.entity.Category;
import com.ecomflow.admin.entity.Product;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service quản lý danh mục, thương hiệu và sản phẩm theo mô hình Java OOP thuần.
 */
public interface CatalogService {
    List<ProductResponse> getProducts(String keyword, String categoryId, String brandId, BigDecimal minPrice, BigDecimal maxPrice);
    ProductResponse getProductById(String productId);
    ProductResponse createProduct(ProductCreateRequest request);
    List<Category> getAllCategories();
    List<Brand> getAllBrands();
    void addCategory(Category category);
    void addBrand(Brand brand);
    void addProduct(Product product);
    Product findProductEntityById(String productId);
    List<Product> getAllProductEntities();
}
