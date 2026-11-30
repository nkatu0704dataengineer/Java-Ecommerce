package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.common.exception.BadRequestException;
import com.ecomflow.admin.common.exception.ResourceNotFoundException;
import com.ecomflow.admin.dto.request.StockAdjustmentRequest;
import com.ecomflow.admin.dto.response.InventoryResponse;
import com.ecomflow.admin.entity.Product;
import com.ecomflow.admin.entity.SubProduct;
import com.ecomflow.admin.entity.SubProductId;
import com.ecomflow.admin.entity.Subsidiary;
import com.ecomflow.admin.service.CatalogService;
import com.ecomflow.admin.service.InventoryService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Cài đặt InventoryService bằng Java Collections thuần trên bộ nhớ.
 */
public class InventoryServiceImpl implements InventoryService {

    private final Map<String, Subsidiary> subsidiaries = new LinkedHashMap<>();
    private final Map<SubProductId, SubProduct> stockMap = new LinkedHashMap<>();
    private CatalogService catalogService;

    public InventoryServiceImpl() {
    }

    public InventoryServiceImpl(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    public void setCatalogService(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @Override
    public List<InventoryResponse> getInventory(String subsidiaryId, String keyword, Boolean isLowStock) {
        return stockMap.values().stream()
                .filter(sp -> {
                    if (subsidiaryId != null && !subsidiaryId.isBlank()) {
                        if (sp.getId() == null || !subsidiaryId.equalsIgnoreCase(sp.getId().getSubsidiaryId())) {
                            return false;
                        }
                    }
                    if (keyword != null && !keyword.isBlank()) {
                        String lowerKw = keyword.toLowerCase();
                        boolean matchProdId = sp.getProduct() != null && sp.getProduct().getProductId().toLowerCase().contains(lowerKw);
                        boolean matchProdName = sp.getProduct() != null && sp.getProduct().getProductName().toLowerCase().contains(lowerKw);
                        if (!matchProdId && !matchProdName) return false;
                    }
                    if (isLowStock != null && isLowStock) {
                        if (sp.getQuantity() == null || sp.getQuantity() >= 5) {
                            return false;
                        }
                    }
                    return true;
                })
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public InventoryResponse adjustStock(StockAdjustmentRequest request) {
        if (request == null) {
            throw new BadRequestException("Yêu cầu điều chỉnh tồn kho không được để trống");
        }
        if (request.getSubsidiaryId() == null || request.getSubsidiaryId().isBlank()) {
            throw new BadRequestException("Mã chi nhánh không được để trống");
        }
        if (request.getProductId() == null || request.getProductId().isBlank()) {
            throw new BadRequestException("Mã sản phẩm không được để trống");
        }
        if (request.getChangeQuantity() == null || request.getChangeQuantity() <= 0) {
            throw new BadRequestException("Số lượng thay đổi phải lớn hơn 0");
        }
        if (request.getAdjustType() == null || (!request.getAdjustType().equalsIgnoreCase("IN") && !request.getAdjustType().equalsIgnoreCase("OUT"))) {
            throw new BadRequestException("Loại điều chỉnh phải là IN hoặc OUT");
        }

        SubProduct subProduct = findSubProduct(request.getSubsidiaryId(), request.getProductId());

        if (request.getAdjustType().equalsIgnoreCase("IN")) {
            subProduct.increaseStock(request.getChangeQuantity());
        } else {
            subProduct.decreaseStock(request.getChangeQuantity());
        }

        return mapToResponse(subProduct);
    }

    @Override
    public List<Subsidiary> getAllSubsidiaries() {
        return new ArrayList<>(subsidiaries.values());
    }

    @Override
    public void addSubsidiary(Subsidiary subsidiary) {
        if (subsidiary != null && subsidiary.getSubId() != null) {
            subsidiaries.put(subsidiary.getSubId(), subsidiary);
        }
    }

    @Override
    public void addSubProduct(SubProduct subProduct) {
        if (subProduct != null && subProduct.getId() != null) {
            stockMap.put(subProduct.getId(), subProduct);
            if (subProduct.getSubsidiary() != null) {
                addSubsidiary(subProduct.getSubsidiary());
            }
        }
    }

    @Override
    public SubProduct findSubProduct(String subsidiaryId, String productId) {
        SubProductId key = new SubProductId(subsidiaryId, productId);
        SubProduct sp = stockMap.get(key);
        if (sp == null) {
            // Tự động khởi tạo nếu chi nhánh và sản phẩm hợp lệ
            Subsidiary sub = subsidiaries.get(subsidiaryId);
            if (sub == null) {
                sub = new Subsidiary(subsidiaryId, "Showroom " + subsidiaryId, "0900000000", "2024-01-01", "Phố", "Quận", "Hà Nội");
                subsidiaries.put(subsidiaryId, sub);
            }
            Product prod = null;
            if (catalogService != null) {
                try {
                    prod = catalogService.findProductEntityById(productId);
                } catch (Exception ignored) {
                }
            }
            if (prod == null) {
                prod = new Product(productId, "Sản phẩm " + productId, null, null, java.math.BigDecimal.valueOf(100000));
            }
            sp = new SubProduct(key, sub, prod, 0);
            stockMap.put(key, sp);
        }
        return sp;
    }

    @Override
    public List<SubProduct> getAllSubProductEntities() {
        return new ArrayList<>(stockMap.values());
    }

    @Override
    public long countLowStock() {
        return stockMap.values().stream().filter(SubProduct::isLowStock).count();
    }

    private InventoryResponse mapToResponse(SubProduct sp) {
        String status = "IN_STOCK";
        if (sp.getQuantity() == null || sp.getQuantity() == 0) {
            status = "OUT_OF_STOCK";
        } else if (sp.getQuantity() < 5) {
            status = "LOW_STOCK";
        }

        return new InventoryResponse(
                sp.getId() != null ? sp.getId().getSubsidiaryId() : null,
                sp.getSubsidiary() != null ? sp.getSubsidiary().getSubName() : null,
                sp.getSubsidiary() != null ? sp.getSubsidiary().getSubCity() : null,
                sp.getId() != null ? sp.getId().getProductId() : null,
                sp.getProduct() != null ? sp.getProduct().getProductName() : null,
                sp.getQuantity(),
                status,
                sp.getUpdatedAt() != null ? sp.getUpdatedAt() : sp.getCreatedAt()
        );
    }
}
