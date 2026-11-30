package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.request.StockAdjustmentRequest;
import com.ecomflow.admin.dto.response.InventoryResponse;
import com.ecomflow.admin.entity.SubProduct;
import com.ecomflow.admin.entity.Subsidiary;

import java.util.List;

/**
 * Service quản lý tồn kho đa chi nhánh (Omnichannel Inventory) theo mô hình Java OOP thuần.
 */
public interface InventoryService {
    List<InventoryResponse> getInventory(String subsidiaryId, String keyword, Boolean isLowStock);
    InventoryResponse adjustStock(StockAdjustmentRequest request);
    List<Subsidiary> getAllSubsidiaries();
    void addSubsidiary(Subsidiary subsidiary);
    void addSubProduct(SubProduct subProduct);
    SubProduct findSubProduct(String subsidiaryId, String productId);
    List<SubProduct> getAllSubProductEntities();
    long countLowStock();
}
