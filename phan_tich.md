# PHÂN TÍCH GIẢI PHÁP: BẢO MẬT ĐỘNG BẰNG CUSTOM ANNOTATION

## 1. Định nghĩa Input / Output

### Input
| Thành phần | Mô tả | Ví dụ |
|------------|-------|-------|
| `amount` (double) | Số tiền giao dịch | `1000000.0` |
| `toUser` (String) | Người nhận (chuyển khoản) | `"0987654321"` |
| `otp` (String) | Mã OTP do user nhập, có thể là `null` hoặc chuỗi rỗng `""` | `"123456"`, `""`, `null` |

### Output (chuẩn hóa)
| Trường hợp | Kết quả trả về |
|------------|----------------|
| OTP hợp lệ | `"Rút tiền thành công"` / `"Chuyển khoản thành công"` |
| OTP sai (khớp với `verifyOtp` trả về `false`) | `"Giao dịch thất bại: Mã OTP không chính xác"` |
| OTP rỗng (`""` hoặc `null`) | `"Giao dịch thất bại: Mã OTP không được để trống"` |

> **Bẫy dữ liệu (data trap)**: Hệ thống phải phát hiện và xử lý riêng biệt trường hợp OTP rỗng/null trước khi gọi `verifyOtp()`.

---

## 2. Tại sao dùng Custom Annotation (@RequiresOTP) thay vì Pointcut quét theo tên hàm?

| Tiêu chí | Pointcut theo tên hàm (VD: `execution(* *.*(..))` + tên chứa "withdraw" hoặc "transfer") | Custom Annotation @RequiresOTP |
|----------|---------------------------------------------------------------------------------------------|-------------------------------|
| **Khả năng đọc code** | Logic bảo mật nằm ngoài code Java chính, dev mới khó biết hàm nào được bảo vệ | Đánh dấu trực tiếp trên hàm → rõ ràng ngay khi đọc code |
| **Rủi ro thay đổi tên hàm** | Nếu đổi tên `withdraw` thành `performWithdraw`, aspect có thể bị hỏng âm thầm | Không ảnh hưởng, annotation vẫn còn trên hàm |
| **Thiết kế mở rộng** | Muốn thêm hàm mới cần OTP → phải đảm bảo tên theo quy tắc (dễ sai sót) | Chỉ cần thêm `@RequiresOTP` → an toàn, tuân thủ nguyên lý Open/Closed |
| **Tách biệt cross-cutting concern** | Vẫn dùng được, nhưng thiếu tính khai báo (declarative) | Cách tiếp cận AOP chuẩn, tách hoàn toàn bảo mật khỏi business logic |
| **Kiểm soát ngoại lệ (exception)** | Khó đánh dấu chỉ một vài method cụ thể trong class có nhiều method | Linh hoạt: chỉ method nào có annotation mới bị chặn |
| **Tái sử dụng ở nhiều dự án** | Phụ thuộc vào naming convention của từng dự án | Annotation là chuẩn, có thể đóng gói thành thư viện |

> **Kết luận**: Custom Annotation tối ưu hơn trong môi trường phát triển nhóm, dễ bảo trì, tránh lỗi do đặt tên không chuẩn, và thể hiện rõ **intention** (ý đồ) của lập trình viên.

---
