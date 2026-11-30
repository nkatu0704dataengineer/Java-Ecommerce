package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.request.AssignProductPromotionRequest;
import com.ecomflow.admin.dto.response.PromotionResponse;
import com.ecomflow.admin.entity.ProgramSale;

import java.util.List;

/**
 * Service quản lý chiến dịch khuyến mãi theo mô hình Java OOP thuần.
 */
public interface PromotionService {
    List<PromotionResponse> getPromotions();
    void assignProductToPromotion(AssignProductPromotionRequest request);
    void addProgramSale(ProgramSale sale);
    ProgramSale findProgramSaleEntityById(String saleId);
    List<ProgramSale> getAllProgramSaleEntities();
}
