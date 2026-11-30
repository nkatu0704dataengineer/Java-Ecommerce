package com.ecomflow.admin;

import com.ecomflow.admin.common.exception.BadRequestException;
import com.ecomflow.admin.dto.request.AssignProductPromotionRequest;
import com.ecomflow.admin.dto.request.ProductCreateRequest;
import com.ecomflow.admin.dto.request.ReviewReplyRequest;
import com.ecomflow.admin.dto.request.StockAdjustmentRequest;
import com.ecomflow.admin.dto.response.*;
import com.ecomflow.admin.entity.*;
import com.ecomflow.admin.service.impl.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Bộ kiểm thử đơn vị OOP thuần (Core Java 21 Unit Tests)")
public class EcomFlowOopTest {

    private CatalogServiceImpl catalogService;
    private CustomerServiceImpl customerService;
    private InventoryServiceImpl inventoryService;
    private OrderServiceImpl orderService;
    private PromotionServiceImpl promotionService;
    private ReviewAndStaffServiceImpl reviewService;
    private DashboardServiceImpl dashboardService;

    @BeforeEach
    void setUp() {
        catalogService = new CatalogServiceImpl();
        customerService = new CustomerServiceImpl();
        inventoryService = new InventoryServiceImpl(catalogService);
        orderService = new OrderServiceImpl();
        promotionService = new PromotionServiceImpl();
        reviewService = new ReviewAndStaffServiceImpl();
        dashboardService = new DashboardServiceImpl(orderService, customerService, inventoryService, reviewService);

        // Seed basic fixtures
        Category c1 = new Category("CAT01", "Điện tử");
        Brand b1 = new Brand("BRAND01", "Apple", "Mỹ");
        catalogService.addCategory(c1);
        catalogService.addBrand(b1);

        Product p1 = new Product("PR001", "iPhone 16", c1, b1, new BigDecimal("30000000"));
        catalogService.addProduct(p1);

        Subsidiary s1 = new Subsidiary("SUB_01", "Showroom HN", "0243888999", "2020-01-01", "Tràng Tiền", "Hoàn Kiếm", "Hà Nội");
        inventoryService.addSubsidiary(s1);

        SubProduct sp1 = new SubProduct("SUB_01", "PR001", s1, p1, 20);
        inventoryService.addSubProduct(sp1);

        Customer cus1 = new Customer("ACC0001", "CUS001", "Ngô", "Tú", "tu@ecomflow.vn", "0988776655", "Nam", "1998-07-04", 28, "Cầu Giấy", "Hà Nội", "tu.ngo", "DIAMOND", true, 700);
        customerService.addCustomer(cus1);

        Employee emp1 = new Employee("EMP001", "Trần", "Minh", "Nam", "0900000000", "minh@ecomflow.vn", "1992-01-01", "Hà Nội", "2022-01-01", "minh.tran", "pass", "Manager", s1);
        reviewService.addEmployee(emp1);

        Order ord1 = new Order("ORD001", cus1, emp1, "PENDING", new BigDecimal("30000000"), BigDecimal.ZERO, "Tràng Tiền", "Hoàn Kiếm", "Hà Nội");
        OrderItem oi1 = new OrderItem("ORD001", 1, ord1, p1, s1, 1, p1.getProductListprice(), p1.getProductListprice(), p1.getProductListprice());
        ord1.addItem(oi1);
        Payment pay1 = new Payment("PAY001", ord1, "VNPAY", "PENDING", new BigDecimal("30000000"), null, null);
        ord1.setPayment(pay1);
        orderService.addOrder(ord1);

        Review rev1 = new Review("REV001", ord1, p1, new BigDecimal("3.5"), "Khá ổn", "Máy đẹp dùng tốt");
        reviewService.addReview(rev1);

        ProgramSale sale1 = new ProgramSale("SALE01", "Tết Sale", new BigDecimal("200000"), new BigDecimal("5000000"), LocalDate.now().minusDays(1), LocalDate.now().plusDays(5));
        promotionService.addProgramSale(sale1);
    }

    @Test
    @DisplayName("TC01: Kiểm tra ràng buộc chống trùng mã sản phẩm (Duplicate PK)")
    void testDuplicateProductPrevention() {
        ProductCreateRequest req = new ProductCreateRequest("PR001", "Trùng lặp", "CAT01", "BRAND01", new BigDecimal("1000000"));
        assertThrows(BadRequestException.class, () -> catalogService.createProduct(req));
    }

    @Test
    @DisplayName("TC02: Tạo sản phẩm mới kèm ProductScore 1:1 mặc định 5.0 sao")
    void testCreateProductSuccess() {
        ProductCreateRequest req = new ProductCreateRequest("PR002", "iPhone 16 Pro", "CAT01", "BRAND01", new BigDecimal("35000000"));
        ProductResponse res = catalogService.createProduct(req);
        assertNotNull(res);
        assertEquals("PR002", res.getProductId());
        assertEquals(new BigDecimal("5.0"), res.getAvgRating());
        assertEquals(0, res.getReviewCount());
    }

    @Test
    @DisplayName("TC03: Kiểm tra chống xuất âm kho (Negative Stock Prevention)")
    void testNegativeStockPrevention() {
        StockAdjustmentRequest req = new StockAdjustmentRequest("SUB_01", "PR001", "OUT", 999999);
        assertThrows(BadRequestException.class, () -> inventoryService.adjustStock(req));
    }

    @Test
    @DisplayName("TC04: Nhập kho thành công cập nhật số lượng tồn chính xác")
    void testStockIncrease() {
        StockAdjustmentRequest req = new StockAdjustmentRequest("SUB_01", "PR001", "IN", 30);
        InventoryResponse res = inventoryService.adjustStock(req);
        assertEquals(50, res.getQuantity());
        assertEquals("IN_STOCK", res.getStockStatus());
    }

    @Test
    @DisplayName("TC05: Khóa mềm (Soft Toggle) trạng thái khách hàng")
    void testCustomerSoftToggle() {
        CustomerResponse r1 = customerService.toggleCustomerActive("ACC0001");
        assertFalse(r1.getIsActive());

        CustomerResponse r2 = customerService.toggleCustomerActive("ACC0001");
        assertTrue(r2.getIsActive());
    }

    @Test
    @DisplayName("TC06: Cập nhật vòng đời đơn hàng và đối soát thanh toán tự động")
    void testOrderStatusTransition() {
        OrderResponse res = orderService.updateOrderStatus("ORD001", "DELIVERED");
        assertEquals("DELIVERED", res.getOrderStatus());
        assertNotNull(res.getDeliveredAt());
        assertNotNull(res.getPayment());
        assertEquals("COMPLETED", res.getPayment().getPaymentStatus());
    }

    @Test
    @DisplayName("TC07: Phản hồi đánh giá CSKH và phân tích cảm xúc NLP")
    void testReviewReplyAndSentiment() {
        ReviewResponse res = reviewService.replyToReview("REV001", new ReviewReplyRequest("Cảm ơn quý khách!"));
        assertTrue(res.getHasReply());
        assertNotNull(res.getRepliedAt());
        assertEquals("NEUTRAL", res.getReviewSentiment());
    }

    @Test
    @DisplayName("TC08: Tổng hợp KPI điều hành cho Executive Dashboard")
    void testDashboardKpiComputation() {
        DashboardKpiResponse kpis = dashboardService.getExecutiveKpis();
        assertEquals(new BigDecimal("30000000"), kpis.getTotalRevenue());
        assertEquals(1L, kpis.getTotalOrders());
        assertEquals(1L, kpis.getActiveCustomers());
    }

    @Test
    @DisplayName("TC09: Gán sản phẩm vào chương trình khuyến mãi qua Composite PK")
    void testPromotionAssignment() {
        AssignProductPromotionRequest req = new AssignProductPromotionRequest("SALE01", "PR001");
        promotionService.assignProductToPromotion(req);
        List<PromotionResponse> promos = promotionService.getPromotions();
        assertEquals(1, promos.size());
        assertEquals(1, promos.get(0).getAssignedProductsCount());
    }
}
