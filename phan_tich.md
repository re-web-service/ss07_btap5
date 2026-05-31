# THIẾT KẾ KIẾN TRÚC - CỖ MÁY GIÁM SÁT GIAO DỊCH TẬP TRUNG

# 1. Mục tiêu kiến trúc

Hệ thống yêu cầu:

* Service phải sạch tuyệt đối
* Không chứa:

  * logging
  * validation
  * security
  * kiểm duyệt giao dịch
* Mọi tác vụ phụ phải được bóc tách bằng AOP

---

# 2. Phân lớp xử lý

## Controller Layer

### Nhiệm vụ

* nhận HTTP request
* gọi service
* trả response

### Không xử lý

* validation nghiệp vụ
* logging
* kiểm duyệt rủi ro

---

## AOP Layer

### Nhiệm vụ chính

#### 1. Validation dữ liệu

Kiểm tra:

* amount âm
* ví nhận quá ngắn

#### 2. Kiểm duyệt giao dịch lớn

Nếu giao dịch > 10,000 USD:

* chặn giao dịch
* ném `HighRiskException`

#### 3. Logging/Audit

Ghi log:

* method
* amount
* wallet
* lỗi phát sinh

---

## Service Layer

### Chỉ giữ logic cốt lõi

Ví dụ:

```java id="v0b8k3"
return "Giao dịch thành công";
```

Không chứa:

* if validation
* try-catch
* logging
* kiểm tra risk

---

# 3. Luồng hoạt động

Client
↓
Controller
↓
AOP Validation & Risk Control
↓
Service thực thi giao dịch
↓
AOP Logging
↓
GlobalExceptionHandler
↓
JSON Response

---

# 4. Lợi ích kiến trúc

## Separation of Concerns

Tách riêng:

* business logic
* validation
* security
* logging

---

## Clean Service

Service ngắn gọn, dễ đọc.

---

## Dễ mở rộng

Có thể thêm:

* Anti Fraud
* AI Detection
* Rate Limiting
* Audit Tracking

mà không sửa business logic.

---

# 5. Bẫy dữ liệu cần xử lý

## Amount âm

Ví dụ:

```java id="c9u8x1"
-5000
```

→ Invalid transaction.

---

## Ví nhận quá ngắn

Ví dụ:

```java id="v7n1k5"
"abc"
```

→ InvalidAddressException.

---

## Giao dịch lớn

Ví dụ:

```java id="g6f2q9"
50000 USD
```

→ HighRiskException.
