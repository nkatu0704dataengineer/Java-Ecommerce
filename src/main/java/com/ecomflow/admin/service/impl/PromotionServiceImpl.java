package com.ecomflow.admin.service.impl;

import com.ecomflow.admin.common.exception.BadRequestException;
import com.ecomflow.admin.common.exception.ResourceNotFoundException;
import com.ecomflow.admin.dto.request.AssignProductPromotionRequest;
import com.ecomflow.admin.dto.response.PromotionResponse;
import com.ecomflow.admin.entity.ProductSale;
import com.ecomflow.admin.entity.ProductSaleId;
import com.ecomflow.admin.entity.ProgramSale;
import com.ecomflow.admin.service.PromotionService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Cài đặt PromotionService bằng Java Collections thuần trên bộ nhớ.
 */
public class PromotionServiceImpl implements PromotionService {

    private final Map<String, ProgramSale> promotions = new LinkedHashMap<>();
    private final Map<ProductSaleId, ProductSale> assignedProducts = new LinkedHashMap<>();

    public PromotionServiceImpl() {
    }

    @Override
    public List<PromotionResponse> getPromotions() {
        return promotions.values().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void assignProductToPromotion(AssignProductPromotionRequest request) {
        if (request == null) {
            throw new BadRequestException("Dữ liệu gán khuyến mãi không được để trống");
        }
        if (request.getSaleId() == null || request.getSaleId().isBlank()) {
            throw new BadRequestException("Mã chiến dịch không được để trống");
        }
        if (request.getProductId() == null || request.getProductId().isBlank()) {
            throw new BadRequestException("Mã sản phẩm không được để trống");
        }

        ProgramSale sale = findProgramSaleEntityById(request.getSaleId());
        ProductSaleId id = new ProductSaleId(request.getProductId(), request.getSaleId());
        ProductSale productSale = new ProductSale(id, null, sale);
        assignedProducts.put(id, productSale);
    }

    @Override
    public void addProgramSale(ProgramSale sale) {
        if (sale != null && sale.getSaleId() != null) {
            promotions.put(sale.getSaleId(), sale);
        }
    }

    @Override
    public ProgramSale findProgramSaleEntityById(String saleId) {
        ProgramSale sale = promotions.get(saleId);
        if (sale == null) {
            throw new ResourceNotFoundException("Không tìm thấy chương trình khuyến mãi với mã: " + saleId);
        }
        return sale;
    }

    @Override
    public List<ProgramSale> getAllProgramSaleEntities() {
        return new ArrayList<>(promotions.values());
    }

    private PromotionResponse mapToResponse(ProgramSale s) {
        int count = (int) assignedProducts.keySet().stream()
                .filter(id -> s.getSaleId().equalsIgnoreCase(id.getSaleId()))
                .count();

        return new PromotionResponse(
                s.getSaleId(),
                s.getSaleName(),
                s.getDiscountValue(),
                s.getMinOrderValue(),
                s.getStartDate(),
                s.getEndDate(),
                s.getStatus(),
                count
        );
    }
}
