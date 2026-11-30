package com.ecomflow.admin.service;

import com.ecomflow.admin.dto.response.DashboardKpiResponse;

/**
 * Service tổng hợp KPI điều hành cho Executive Dashboard theo mô hình Java OOP thuần.
 */
public interface DashboardService {
    DashboardKpiResponse getExecutiveKpis();
}
