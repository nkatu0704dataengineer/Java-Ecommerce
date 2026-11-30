package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.common.exception.BadRequestException;
import com.ecomflow.admin.common.exception.ResourceNotFoundException;
import com.ecomflow.admin.dto.request.ProductCreateRequest;
import com.ecomflow.admin.dto.response.ProductResponse;
import com.ecomflow.admin.entity.Brand;
import com.ecomflow.admin.entity.Category;
import com.ecomflow.admin.entity.Product;
import com.ecomflow.admin.entity.ProductScore;
import com.ecomflow.admin.service.CatalogService;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Cài đặt CatalogService bằng Java Collections thuần trên bộ nhớ.
 */
public class CatalogServiceImpl implements CatalogService {

    private final Map<String, Category> categories = new LinkedHashMap<>();
    private final Map<String, Brand> brands = new LinkedHashMap<>();
    private final Map<String, Product> products = new LinkedHashMap<>();

    public CatalogServiceImpl() {
    }

    @Override
    public List<ProductResponse> getProducts(String keyword, String categoryId, String brandId, BigDecimal minPrice, BigDecimal maxPrice) {
        return products.values().stream()
                .filter(p -> {
                    if (keyword != null && !keyword.isBlank()) {
                        String lowerKw = keyword.toLowerCase();
                        boolean matchName = p.getProductName() != null && p.getProductName().toLowerCase().contains(lowerKw);
                        boolean matchId = p.getProductId() != null && p.getProductId().toLowerCase().contains(lowerKw);
                        if (!matchName && !matchId) return false;
                    }
                    if (categoryId != null && !categoryId.isBlank()) {
                        if (p.getCategory() == null || !categoryId.equalsIgnoreCase(p.getCategory().getCateId())) {
                            return false;
                        }
                    }
                    if (brandId != null && !brandId.isBlank()) {
                        if (p.getBrand() == null || !brandId.equalsIgnoreCase(p.getBrand().getBrandId())) {
                            return false;
                        }
                    }
                    if (minPrice != null && p.getProductListprice() != null && p.getProductListprice().compareTo(minPrice) < 0) {
                        return false;
                    }
                    if (maxPrice != null && p.getProductListprice() != null && p.getProductListprice().compareTo(maxPrice) > 0) {
                        return false;
                    }
                    return true;
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getProductById(String productId) {
        Product product = findProductEntityById(productId);
        return mapToResponse(product);
    }

    @Override
    public ProductResponse createProduct(ProductCreateRequest request) {
        if (request == null) {
            throw new BadRequestException("Dữ liệu sản phẩm không được để trống");
        }
        if (request.getProductId() == null || request.getProductId().isBlank()) {
            throw new BadRequestException("Mã sản phẩm không được để trống");
        }
        if (products.containsKey(request.getProductId())) {
            throw new BadRequestException("Mã sản phẩm '" + request.getProductId() + "' đã tồn tại trong hệ thống");
        }
        if (request.getProductName() == null || request.getProductName().isBlank()) {
            throw new BadRequestException("Tên sản phẩm không được để trống");
        }
        if (request.getProductListprice() == null || request.getProductListprice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Giá sản phẩm phải lớn hơn 0");
        }

        Category category = categories.get(request.getCategoryId());
        if (category == null) {
            category = new Category(request.getCategoryId(), "Ngành hàng " + request.getCategoryId());
            categories.put(request.getCategoryId(), category);
        }

        Brand brand = brands.get(request.getBrandId());
        if (brand == null) {
            brand = new Brand(request.getBrandId(), "Thương hiệu " + request.getBrandId(), "Việt Nam");
            brands.put(request.getBrandId(), brand);
        }

        Product product = new Product(
                request.getProductId(),
                request.getProductName(),
                category,
                brand,
                request.getProductListprice()
        );
        product.setProductVersion(request.getProductVersion());
        product.setProductWeightG(request.getProductWeightG());
        product.setProductDescription(request.getProductDescription());
        product.setProductPhotosLink(request.getProductPhotosLink());

        ProductScore score = new ProductScore(product.getProductId(), product, 0, new BigDecimal("5.0"));
        product.setScore(score);

        products.put(product.getProductId(), product);
        return mapToResponse(product);
    }

    @Override
    public List<Category> getAllCategories() {
        return new ArrayList<>(categories.values());
    }

    @Override
    public List<Brand> getAllBrands() {
        return new ArrayList<>(brands.values());
    }

    @Override
    public void addCategory(Category category) {
        if (category != null && category.getCateId() != null) {
            categories.put(category.getCateId(), category);
        }
    }

    @Override
    public void addBrand(Brand brand) {
        if (brand != null && brand.getBrandId() != null) {
            brands.put(brand.getBrandId(), brand);
        }
    }

    @Override
    public void addProduct(Product product) {
        if (product != null && product.getProductId() != null) {
            products.put(product.getProductId(), product);
            if (product.getCategory() != null) {
                addCategory(product.getCategory());
            }
            if (product.getBrand() != null) {
                addBrand(product.getBrand());
            }
        }
    }

    @Override
    public Product findProductEntityById(String productId) {
        Product product = products.get(productId);
        if (product == null) {
            throw new ResourceNotFoundException("Không tìm thấy sản phẩm với mã: " + productId);
        }
        return product;
    }

    @Override
    public List<Product> getAllProductEntities() {
        return new ArrayList<>(products.values());
    }

    private ProductResponse mapToResponse(Product p) {
        BigDecimal score = p.getScore() != null ? p.getScore().getAvgRating() : p.getProductRating();
        Integer reviewCount = p.getScore() != null ? p.getScore().getReviewCount() : p.getReviewCount();

        return new ProductResponse(
                p.getProductId(),
                p.getProductName(),
                p.getProductVersion(),
                p.getCategory() != null ? p.getCategory().getCateId() : null,
                p.getCategory() != null ? p.getCategory().getCateName() : null,
                p.getBrand() != null ? p.getBrand().getBrandId() : null,
                p.getBrand() != null ? p.getBrand().getBrandName() : null,
                p.getProductListprice(),
                score,
                reviewCount,
                p.getProductStatus(),
                p.getProductWeightG(),
                p.getProductDescription(),
                p.getProductPhotosLink()
        );
    }
}
