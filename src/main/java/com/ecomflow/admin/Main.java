package com.ecomflow.admin;

import com.ecomflow.admin.common.exception.BadRequestException;
import com.ecomflow.admin.dto.request.AssignProductPromotionRequest;
import com.ecomflow.admin.dto.request.ProductCreateRequest;
import com.ecomflow.admin.dto.request.ReviewReplyRequest;
import com.ecomflow.admin.dto.request.StockAdjustmentRequest;
import com.ecomflow.admin.dto.response.*;
import com.ecomflow.admin.entity.*;
import com.ecomflow.admin.service.*;
import com.ecomflow.admin.service.impl.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Lớp khởi chạy chính (Entrypoint) cho hệ thống EcomFlow Admin thuần Java OOP.
 * Minh họa toàn diện 7 phân hệ nghiệp vụ, khởi tạo dữ liệu mẫu trên bộ nhớ (In-Memory Collections).
 */
public class Main {

    public static void main(String[] args) {
        printBanner();

        // 1. Khởi tạo 7 Service độc lập bằng Collections
        CatalogServiceImpl catalogService = new CatalogServiceImpl();
        CustomerServiceImpl customerService = new CustomerServiceImpl();
        InventoryServiceImpl inventoryService = new InventoryServiceImpl(catalogService);
        OrderServiceImpl orderService = new OrderServiceImpl();
        PromotionServiceImpl promotionService = new PromotionServiceImpl();
        ReviewAndStaffServiceImpl reviewAndStaffService = new ReviewAndStaffServiceImpl();
        DashboardServiceImpl dashboardService = new DashboardServiceImpl(orderService, customerService, inventoryService, reviewAndStaffService);

        // 2. Khởi tạo dữ liệu mẫu chuẩn OOP cho 16 bảng
        seedData(catalogService, customerService, inventoryService, orderService, promotionService, reviewAndStaffService);

        System.out.println(">>> [HỆ THỐNG] Nạp dữ liệu ban đầu thành công vào Java Collections (In-Memory)");
        System.out.println();

        // 3. Demo Phân hệ 1: Dashboard KPIs
        demoDashboardKpis(dashboardService);

        // 4. Demo Phân hệ 2: Danh mục & Tạo sản phẩm mới
        demoCatalogModule(catalogService);

        // 5. Demo Phân hệ 3: Điều phối tồn kho & Chống xuất âm kho
        demoInventoryModule(inventoryService);

        // 6. Demo Phân hệ 4: Khách hàng & Khóa mềm tài khoản
        demoCustomerModule(customerService);

        // 7. Demo Phân hệ 5: Vòng đời đơn hàng & Đối soát tài chính
        demoOrderModule(orderService);

        // 8. Demo Phân hệ 6: Phản hồi đánh giá CSKH & Phân tích sắc thái NLP
        demoReviewModule(reviewAndStaffService);

        // 9. Demo Phân hệ 7: Chiến dịch khuyến mãi & Gán sản phẩm
        demoPromotionModule(promotionService);

        printFooter();
    }

    private static void printBanner() {
        System.out.println("=========================================================================================");
        System.out.println("    ECOMFLOW ADMIN v2.0 - PURE JAVA 21 OOP ENTERPRISE MANAGEMENT SYSTEM                  ");
        System.out.println("    Mo hinh: Core Java OOP (No Spring Framework, No DB, Standalone Frontend)            ");
        System.out.println("=========================================================================================");
    }

    private static void printFooter() {
        System.out.println("=========================================================================================");
        System.out.println("    TAT CA CAC PHAN HE OOP DA THUC THI THANH CONG 100%!                                  ");
        System.out.println("    Giao dien Frontend: Mo file 'index.html' bang trinh duyet de trai nghiem Standalone. ");
        System.out.println("=========================================================================================");
    }

    private static void seedData(CatalogServiceImpl catalog, CustomerServiceImpl customerSvc,
                                 InventoryServiceImpl inventorySvc, OrderServiceImpl orderSvc,
                                 PromotionServiceImpl promoSvc, ReviewAndStaffServiceImpl reviewSvc) {
        // Categories & Brands
        Category c1 = new Category("CAT01", "Điện Thoại & Phụ Kiện");
        Category c2 = new Category("CAT02", "Laptop & Máy Tính");
        Category c3 = new Category("CAT03", "Thiết Bị Âm Thanh");
        catalog.addCategory(c1);
        catalog.addCategory(c2);
        catalog.addCategory(c3);

        Brand b1 = new Brand("BRAND01", "Apple", "Hoa Kỳ");
        Brand b2 = new Brand("BRAND02", "Samsung", "Hàn Quốc");
        Brand b3 = new Brand("BRAND03", "Sony", "Nhật Bản");
        catalog.addBrand(b1);
        catalog.addBrand(b2);
        catalog.addBrand(b3);

        // Products
        Product p1 = new Product("PR001", "iPhone 16 Pro Max 256GB", c1, b1, new BigDecimal("34990000"));
        Product p2 = new Product("PR002", "Samsung Galaxy S24 Ultra 512GB", c1, b2, new BigDecimal("31990000"));
        Product p3 = new Product("PR003", "Tai nghe Sony WH-1000XM5", c3, b3, new BigDecimal("8490000"));
        catalog.addProduct(p1);
        catalog.addProduct(p2);
        catalog.addProduct(p3);

        // Subsidiaries
        Subsidiary s1 = new Subsidiary("SUB_01", "Showroom Hoàn Kiếm", "0243888999", "2020-01-15", "12 Tràng Tiền", "Hoàn Kiếm", "Hà Nội");
        Subsidiary s2 = new Subsidiary("SUB_02", "Showroom Quận 1", "0283999888", "2021-05-20", "88 Nguyễn Huệ", "Quận 1", "TP. Hồ Chí Minh");
        inventorySvc.addSubsidiary(s1);
        inventorySvc.addSubsidiary(s2);

        // SubProducts (Inventory)
        SubProduct sp1 = new SubProduct("SUB_01", "PR001", s1, p1, 25);
        SubProduct sp2 = new SubProduct("SUB_01", "PR002", s1, p2, 4); // Low stock (< 5)
        SubProduct sp3 = new SubProduct("SUB_02", "PR001", s2, p1, 15);
        SubProduct sp4 = new SubProduct("SUB_02", "PR003", s2, p3, 2); // Low stock (< 5)
        inventorySvc.addSubProduct(sp1);
        inventorySvc.addSubProduct(sp2);
        inventorySvc.addSubProduct(sp3);
        inventorySvc.addSubProduct(sp4);

        // Customers
        Customer cus1 = new Customer("ACC0001", "CUS001", "Ngô", "Quang Tú", "tu.ngo@ecomflow.vn", "0988776655", "Nam", "1998-07-04", 28, "Cầu Giấy", "Hà Nội", "tu.ngo", "DIAMOND", true, 720);
        Customer cus2 = new Customer("ACC0002", "CUS002", "Nguyễn", "Văn An", "an.nguyen@gmail.com", "0912345678", "Nam", "1995-10-12", 31, "Quận 3", "TP. Hồ Chí Minh", "an.nguyen", "VIP", true, 450);
        customerSvc.addCustomer(cus1);
        customerSvc.addCustomer(cus2);

        // Cart
        Cart cart1 = new Cart("CART001", cus1, "ACTIVE", 2, new BigDecimal("43480000"));
        CartItem ci1 = new CartItem("CART001", 1, cart1, p1, 1, p1.getProductListprice(), p1.getProductListprice(), "2026-11-20 10:00:00");
        CartItem ci2 = new CartItem("CART001", 2, cart1, p3, 1, p3.getProductListprice(), p3.getProductListprice(), "2026-11-20 10:05:00");
        cart1.addItem(ci1);
        cart1.addItem(ci2);
        customerSvc.addCart(cart1);

        // Employees
        Employee emp1 = new Employee("EMP001", "Trần", "Minh", "Nam", "0933221100", "minh.tran@ecomflow.vn", "1992-03-15", "Đống Đa", "2022-01-01", "minh.tran", "pass123", "Quản lý Showroom", s1);
        reviewSvc.addEmployee(emp1);

        // Orders & Payments
        Order ord1 = new Order("ORD001", cus1, emp1, "CONFIRMED", new BigDecimal("34990000"), BigDecimal.ZERO, "12 Tràng Tiền", "Hoàn Kiếm", "Hà Nội");
        OrderItem oi1 = new OrderItem("ORD001", 1, ord1, p1, s1, 1, p1.getProductListprice(), p1.getProductListprice(), p1.getProductListprice());
        ord1.addItem(oi1);
        Payment pay1 = new Payment("PAY001", ord1, "VNPAY_QR", "COMPLETED", new BigDecimal("34990000"), "2026-11-25 14:30:00", null);
        ord1.setPayment(pay1);
        orderSvc.addOrder(ord1);

        Order ord2 = new Order("ORD002", cus2, emp1, "PENDING", new BigDecimal("8490000"), new BigDecimal("30000"), "88 Nguyễn Huệ", "Quận 1", "TP. Hồ Chí Minh");
        OrderItem oi2 = new OrderItem("ORD002", 1, ord2, p3, s2, 1, p3.getProductListprice(), p3.getProductListprice(), new BigDecimal("8490000"));
        ord2.addItem(oi2);
        Payment pay2 = new Payment("PAY002", ord2, "COD", "PENDING", new BigDecimal("8520000"), null, null);
        ord2.setPayment(pay2);
        orderSvc.addOrder(ord2);

        // Reviews
        Review rev1 = new Review("REV001", ord1, p1, new BigDecimal("5.0"), "Chất lượng hoàn hảo", "Giao hàng cực nhanh, máy chính hãng nguyên seal.");
        Review rev2 = new Review("REV002", ord2, p3, new BigDecimal("3.0"), "Âm thanh tốt nhưng hộp hơi móp", "Mong shop đóng gói cẩn thận hơn lần sau.");
        reviewSvc.addReview(rev1);
        reviewSvc.addReview(rev2);

        // Promotions
        ProgramSale ps1 = new ProgramSale("SALE_BF", "Black Friday Siêu Giảm Giá", new BigDecimal("500000"), new BigDecimal("10000000"), LocalDate.now().minusDays(5), LocalDate.now().plusDays(10));
        promoSvc.addProgramSale(ps1);
        promoSvc.assignProductToPromotion(new AssignProductPromotionRequest("SALE_BF", "PR001"));
    }

    private static void demoDashboardKpis(DashboardService dashboardService) {
        System.out.println("--- [1] EXECUTIVE DASHBOARD & BI KPIS ---");
        DashboardKpiResponse kpis = dashboardService.getExecutiveKpis();
        System.out.printf("  * Tổng doanh thu thực thu: %,.0f VNĐ%n", kpis.getTotalRevenue());
        System.out.printf("  * Tổng số đơn hàng: %d đơn%n", kpis.getTotalOrders());
        System.out.printf("  * Khách hàng đang hoạt động: %d tài khoản%n", kpis.getActiveCustomers());
        System.out.printf("  * Cảnh báo sản phẩm chạm đáy kho (<5 cái): %d sản phẩm%n", kpis.getLowStockCount());
        System.out.println("  * Phân bổ sắc thái đánh giá: " + kpis.getSentimentDistribution());
        System.out.println();
    }

    private static void demoCatalogModule(CatalogService catalogService) {
        System.out.println("--- [2] QUẢN LÝ DANH MỤC & SẢN PHẨM ---");
        List<ProductResponse> products = catalogService.getProducts("iPhone", null, null, null, null);
        System.out.printf("  * Tìm kiếm sản phẩm theo từ khóa 'iPhone': Tìm thấy %d sản phẩm%n", products.size());
        for (ProductResponse p : products) {
            System.out.printf("    - [%s] %s | Giá: %,.0f VNĐ | Đánh giá: %.1f sao (%d reviews)%n",
                    p.getProductId(), p.getProductName(), p.getProductListprice(), p.getAvgRating(), p.getReviewCount());
        }

        // Test tạo sản phẩm mới có kiểm tra chống trùng khóa chính
        try {
            catalogService.createProduct(new ProductCreateRequest("PR001", "Duplicate Test", "CAT01", "BRAND01", new BigDecimal("1000000")));
        } catch (BadRequestException e) {
            System.out.println("  * [Assert OOP] Chống trùng mã sản phẩm: " + e.getMessage() + " (PASSED)");
        }
        System.out.println();
    }

    private static void demoInventoryModule(InventoryService inventoryService) {
        System.out.println("--- [3] TỒN KHO ĐA CHI NHÁNH & CHỐNG XUẤT ÂM ---");
        SubProduct sp = inventoryService.findSubProduct("SUB_01", "PR001");
        System.out.printf("  * Tồn kho hiện tại tại SUB_01 / PR001: %d cái%n", sp.getQuantity());

        // Test xuất kho vượt số lượng cho phép
        try {
            inventoryService.adjustStock(new StockAdjustmentRequest("SUB_01", "PR001", "OUT", 999999));
        } catch (BadRequestException e) {
            System.out.println("  * [Assert OOP] Ngăn chặn xuất âm kho: " + e.getMessage() + " (PASSED)");
        }

        // Nhập thêm 50 sản phẩm
        InventoryResponse updated = inventoryService.adjustStock(new StockAdjustmentRequest("SUB_01", "PR001", "IN", 50));
        System.out.printf("  * Nhập thêm +50 sản phẩm thành công: Tồn kho mới = %d cái (Trạng thái: %s)%n",
                updated.getQuantity(), updated.getStockStatus());
        System.out.println();
    }

    private static void demoCustomerModule(CustomerService customerService) {
        System.out.println("--- [4] KHÁCH HÀNG & KHÓA MỀM TÀI KHOẢN (SOFT TOGGLE) ---");
        Customer cus = customerService.findCustomerEntityById("ACC0001");
        System.out.printf("  * Khách hàng: %s | Hạng: %s | Trạng thái ban đầu: isActive = %b%n",
                cus.getFullName(), cus.getCustomerRank(), cus.getIsActive());

        CustomerResponse toggled1 = customerService.toggleCustomerActive("ACC0001");
        System.out.printf("  * Sau khi bấm khóa mềm: isActive = %b%n", toggled1.getIsActive());

        CustomerResponse toggled2 = customerService.toggleCustomerActive("ACC0001");
        System.out.printf("  * Sau khi bấm mở khóa lại: isActive = %b (Khôi phục toàn vẹn)%n", toggled2.getIsActive());
        System.out.println();
    }

    private static void demoOrderModule(OrderService orderService) {
        System.out.println("--- [5] VÒNG ĐỜI ĐƠN HÀNG & ĐỐI SOÁT TÀI CHÍNH ---");
        OrderResponse ord = orderService.getOrderDetail("ORD002");
        System.out.printf("  * Đơn hàng ORD002: Trạng thái hiện tại = %s | Tổng tiền: %,.0f VNĐ%n",
                ord.getOrderStatus(), ord.getTotalAmount());

        // Cập nhật trạng thái sang DELIVERED
        OrderResponse delivered = orderService.updateOrderStatus("ORD002", "DELIVERED");
        System.out.printf("  * Cập nhật sang 'DELIVERED': Trạng thái mới = %s | Thời điểm giao = %s%n",
                delivered.getOrderStatus(), delivered.getDeliveredAt());
        System.out.printf("  * Đối soát thanh toán tự động: Trạng thái giao dịch = %s%n",
                delivered.getPayment() != null ? delivered.getPayment().getPaymentStatus() : "N/A");
        System.out.println();
    }

    private static void demoReviewModule(ReviewAndStaffService reviewService) {
        System.out.println("--- [6] PHẢN HỒI ĐÁNH GIÁ CSKH & SẮC THÁI NLP ---");
        Review rev = reviewService.findReviewEntityById("REV002");
        System.out.printf("  * Đánh giá REV002: Điểm: %.1f sao | Sắc thái NLP: %s | Đã trả lời: %b%n",
                rev.getReviewScore(), rev.getReviewSentiment(), rev.getHasReply());

        ReviewResponse replied = reviewService.replyToReview("REV002",
                new ReviewReplyRequest("Dạ EcomFlow xin chân thành cảm ơn phản hồi của anh, shop sẽ nâng cấp hộp chống sốc ngay ạ!"));
        System.out.printf("  * CSKH đã gửi phản hồi: hasReply = %b | Thời điểm trả lời = %s%n",
                replied.getHasReply(), replied.getRepliedAt());
        System.out.println();
    }

    private static void demoPromotionModule(PromotionService promotionService) {
        System.out.println("--- [7] CHIẾN DỊCH KHUYẾN MÃI & KHÓA PHỨC HỢP COMPOSITE PK ---");
        List<PromotionResponse> promos = promotionService.getPromotions();
        for (PromotionResponse p : promos) {
            System.out.printf("  * Chiến dịch: [%s] %s | Giảm: %,.0f VNĐ | Trạng thái: %s | Số SP áp dụng: %d%n",
                    p.getSaleId(), p.getSaleName(), p.getDiscountValue(), p.getStatus(), p.getAssignedProductsCount());
        }
        System.out.println();
    }
}
