# EcomFlow Admin v2.0

<div align="center">

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5.10.3-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8%2B-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-Pure%20Java%20OOP-blue?style=for-the-badge)
![Frontend](https://img.shields.io/badge/Frontend-Standalone%20HTML%2FCSS%2FJS-orange?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

**Hệ thống quản trị thương mại điện tử — Pure Java 21 OOP & Standalone Frontend**

*Không phụ thuộc Spring Boot · Không cần Database · Chạy được ngay lập tức*

</div>

---

## 📋 Tổng Quan

**EcomFlow Admin v2.0** là hệ thống quản trị thương mại điện tử được xây dựng hoàn toàn bằng **Core Java 21 thuần** theo mô hình hướng đối tượng (OOP), kết hợp **giao diện frontend tĩnh độc lập** (HTML/CSS/JS). Dự án thể hiện năng lực thiết kế OOP chuẩn doanh nghiệp mà không phụ thuộc vào bất kỳ framework nặng nào.

### 7 Module Nghiệp Vụ Cốt Lõi

| # | Module | Mô tả |
|---|--------|--------|
| 1 | 📊 **Dashboard KPIs** | Doanh thu, đơn hàng, tỷ lệ chuyển đổi, cảnh báo tồn kho thấp |
| 2 | 📦 **Catalog** | Quản lý sản phẩm, danh mục, thương hiệu |
| 3 | 🏭 **Inventory** | Điều chỉnh tồn kho, quản lý kho con (SubProduct) |
| 4 | 👥 **Customers** | Hồ sơ khách hàng, kích hoạt/vô hiệu hoá (Soft Toggle) |
| 5 | 🛒 **Orders** | Vòng đời đơn hàng qua State Machine (PENDING → SHIPPED → DELIVERED) |
| 6 | ⭐ **Reviews & Staff** | Phân tích sentiment, phản hồi đánh giá, quản lý nhân viên |
| 7 | 🏷️ **Promotions** | Chương trình khuyến mãi, trạng thái ACTIVE/SCHEDULED/EXPIRED |

---

## 🏗️ Kiến Trúc Hệ Thống

```
┌─────────────────────────────────────────────────────┐
│              EcomFlow Admin v2.0                    │
├─────────────────────────────────────────────────────┤
│  FRONTEND (Standalone)                              │
│  ┌──────────────┐  ┌────────────┐  ┌─────────────┐ │
│  │  index.html  │  │ css/       │  │ js/         │ │
│  │  (7 modules) │  │ style.css  │  │ app.js      │ │
│  └──────────────┘  └────────────┘  │ mock-data.js│ │
│                                    └─────────────┘ │
├─────────────────────────────────────────────────────┤
│  BACKEND (Core Java 21 — Console Demo)              │
│  ┌──────────┐  ┌──────────┐  ┌──────────────────┐  │
│  │ entity/  │  │ service/ │  │  Main.java       │  │
│  │ 16 POJOs │→ │ 7 Impls  │→ │  Console Demo    │  │
│  │ + 4 Keys │  │ HashMap  │  │  (exec:java)     │  │
│  └──────────┘  └──────────┘  └──────────────────┘  │
├─────────────────────────────────────────────────────┤
│  TESTING                                            │
│  ┌────────────────────────────────────────────────┐ │
│  │  EcomFlowOopTest.java  (JUnit 5 · 9 TCs)      │ │
│  └────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────┘
```

---

## 🛠️ Tech Stack

| Thành Phần | Công Nghệ |
|-----------|-----------|
| **Language** | Java 21 (Core Java / OOP thuần) |
| **Build Tool** | Apache Maven 3.8+ (Maven Wrapper included) |
| **Testing** | JUnit Jupiter 5.10.3 |
| **Frontend** | HTML5 · CSS3 · Vanilla JavaScript (ES6+) |
| **UI Framework** | Bootstrap 5 · Chart.js · Bootstrap Icons |
| **Data Layer** | In-Memory Collections (HashMap, ArrayList) |
| **Database** | ❌ Không sử dụng |
| **Spring Boot** | ❌ Không sử dụng |

---

## 🚀 Hướng Dẫn Chạy Dự Án

### Yêu Cầu Hệ Thống

- **Java 21+** — [Download OpenJDK](https://adoptium.net/)
- **Maven 3.8+** *(hoặc dùng Maven Wrapper đi kèm — không cần cài Maven)*

### 1. Clone Dự Án

```bash
git clone https://github.com/nkatu0704dataengineer/Java-Ecommerce.git
cd Java-Ecommerce
```

### 2. Mở Giao Diện Frontend *(Nhanh nhất)*

Chỉ cần **double-click** vào file `index.html` ở thư mục gốc — trình duyệt sẽ mở ngay, không cần server.

> ✅ Giao diện hiển thị đầy đủ 7 module với dữ liệu mock từ `EcomMockData`.  
> ✅ Badge **"Hệ thống: OOP Mock Data (Standalone)"** màu xanh xác nhận chế độ độc lập.

### 3. Chạy Demo Java OOP (Console)

```bash
# Windows
.\mvnw.cmd exec:java

# macOS / Linux
./mvnw exec:java
```

Output mẫu:
```
╔══════════════════════════════════════════════════════╗
║        EcomFlow Admin v2.0 — Pure Java OOP          ║
╚══════════════════════════════════════════════════════╝
[1/7] Dashboard KPIs   ✅
[2/7] Catalog          ✅
[3/7] Inventory        ✅
[4/7] Customers        ✅
[5/7] Orders           ✅
[6/7] Reviews & Staff  ✅
[7/7] Promotions       ✅
```

### 4. Chạy Unit Tests (9 Test Cases)

```bash
# Windows
.\mvnw.cmd clean test

# macOS / Linux
./mvnw clean test
```

Kết quả mong đợi:
```
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0 — BUILD SUCCESS
```

---

## 🧪 Bộ Kiểm Thử OOP

| Order | Test Case | Module | Mô tả |
|-------|-----------|--------|--------|
| TC01 | `testDashboardKpis` | Dashboard | KPI calculations với dữ liệu seed |
| TC02 | `testCatalogProductCreate` | Catalog | Tạo Product mới vào in-memory store |
| TC03 | `testInventoryStockAdjust` | Inventory | Cộng/trừ tồn kho, chặn tồn kho âm |
| TC04 | `testCustomerSoftToggle` | Customers | `toggleActive()` flip boolean state |
| TC05 | `testOrderStateMachine` | Orders | Transition hợp lệ & từ chối transition không hợp lệ |
| TC06 | `testReviewSentimentAnalysis` | Reviews | `analyzeSentiment()` trả về POSITIVE/NEGATIVE |
| TC07 | `testReviewReply` | Reviews | `reply()` gán nội dung và timestamp |
| TC08 | `testPromotionStatus` | Promotions | `getStatus()` → ACTIVE/SCHEDULED/EXPIRED |
| TC09 | `testProductSaleAssignment` | Promotions | Gán sản phẩm vào chương trình khuyến mãi |

---

## 📁 Cấu Trúc Dự Án

```
Java-Ecommerce/
├── index.html                          # Giao diện frontend (mở trực tiếp trên browser)
├── css/
│   └── style.css                       # Red & White Theme (Bootstrap override)
├── js/
│   ├── app.js                          # Logic 7 module (Standalone mode)
│   └── mock-data.js                    # EcomMockData — dữ liệu mẫu
├── src/
│   ├── main/java/com/ecomflow/admin/
│   │   ├── Main.java                   # Entry point — Console demo
│   │   ├── entity/                     # 16 POJO + 4 Composite Keys + BaseAuditEntity
│   │   ├── service/
│   │   │   ├── *Service.java           # 7 Service interfaces
│   │   │   └── impl/                  # 7 ServiceImpl (in-memory Collections)
│   │   ├── dto/
│   │   │   ├── request/               # 4 Request DTOs
│   │   │   └── response/              # 12 Response DTOs
│   │   └── common/exception/          # BadRequestException, ResourceNotFoundException
│   └── test/java/com/ecomflow/admin/
│       └── EcomFlowOopTest.java        # 9 OOP Unit Tests (JUnit 5)
├── pom.xml                             # Pure Java 21 build (no Spring, no DB)
├── PRODUCT.md                          # Tài liệu kỹ thuật chi tiết
└── README.md                           # File này
```

---

## 🎓 Điểm Nổi Bật Kỹ Thuật

- **Pure OOP Design:** 16 Entity class với `private` fields, no-arg/full-arg constructors, Getter/Setter, `equals()`, `hashCode()`, `toString()` chuẩn Java.
- **State Machine:** `Order.transitionToStatus()` kiểm soát luồng trạng thái hợp lệ, ném `BadRequestException` khi vi phạm.
- **Strategy / Template:** `BaseAuditEntity` auto-timestamp `createdAt`/`updatedAt` bằng `LocalDateTime` thuần.
- **Domain Encapsulation:** `SubProduct.decreaseStock()` ngăn tồn kho âm; `ProgramSale.getStatus()` tính trạng thái động từ `LocalDate`.
- **NLP Heuristic:** `Review.analyzeSentiment()` phân loại POSITIVE/NEGATIVE/NEUTRAL từ từ khoá tiếng Việt.
- **Zero Framework Dependency:** Toàn bộ backend chạy trên JDK thuần — không Spring, không Hibernate, không DB driver.

---

## 👨‍💻 Tác Giả

**nkatu0704dataengineer** — [GitHub Profile](https://github.com/nkatu0704dataengineer)

---

## 📄 License

Dự án được phát hành dưới giấy phép [MIT](LICENSE).
