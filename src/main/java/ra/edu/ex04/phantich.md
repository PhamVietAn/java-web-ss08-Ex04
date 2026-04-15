### Phần 1 - Phân tích & Đề xuất đa giải pháp

### 1. Xác định Input/Output
- **Input:** Một đối tượng (Object) của class `RegisterDto` chứa 3 trường: `username`, `password`, và `confirmPassword`.
- **Output:** Trạng thái hợp lệ (Mật khẩu khớp) cho phép tiếp tục luồng xử lý, hoặc ném ra lỗi Validation (Mật khẩu không khớp) chặn request lại.

### 2. Đề xuất 2 giải pháp kỹ thuật

**Giải pháp 1: Xử lý thủ công bên trong Controller hoặc Service (Dùng if-else)**
- **Cách làm:** Để các annotation như `@NotBlank`, `@Size` xử lý các validation cơ bản trên từng trường. Sau đó, tại hàm xử lý đăng ký trong Controller, ta gọi thủ công phương thức `getPassword()` và `getConfirmPassword()` từ DTO ra để dùng lệnh `if (!password.equals(confirmPassword))` so sánh.
- **Hành động khi lỗi:** Nếu không khớp, ta sẽ dùng đối tượng `BindingResult` để ép thêm một lỗi (reject value) vào hệ thống rồi trả về form.

**Giải pháp 2: Viết một Custom Validation áp dụng ở Cấp độ Class (Class-Level Annotation)**
- **Cách làm:** Thay vì đặt Annotation lên từng trường (field-level), ta sẽ tạo ra một Annotation (ví dụ: `@FieldMatch`) và đặt nó **trên cùng của class DTO**.
- **Cơ chế:** Validator tương ứng sẽ nhận vào toàn bộ đối tượng (cả cái class DTO đó), từ đó nó có thể nhìn thấy và lấy ra nhiều trường cùng lúc để so sánh chéo (Cross-field Validation).

---

### Phần 2 - So sánh & Lựa chọn

Dưới đây là bảng đánh giá 2 giải pháp kỹ thuật trên:

| Tiêu chí | Giải pháp 1 (if-else thủ công) | Giải pháp 2 (Class-Level Annotation) |
| :--- | :--- | :--- |
| **Số lượng Boilerplate code** | **Cao.** Phải lặp lại đoạn if-else lấy dữ liệu và tiêm lỗi vào `BindingResult` ở mọi Controller có chứa logic này. | **Rất thấp.** Chỉ cần viết logic 1 lần. Khi sử dụng chỉ cần gắn 1 dòng `@FieldMatch` lên đầu DTO. |
| **Khả năng tái sử dụng** | **Thấp.** Controller nào cần so sánh mật khẩu đều phải copy/paste lại đoạn if-else. | **Rất cao.** Có thể tái sử dụng cho tính năng Đổi mật khẩu, hoặc thậm chí dùng để so sánh 2 trường bất kỳ (vd: `email` và `confirmEmail`). |
| **Separation of Concerns (SoC)** | **Vi phạm nghiêm trọng.** Controller nên chỉ làm nhiệm vụ điều hướng (routing), không nên chứa logic xác thực dữ liệu. | **Tuân thủ xuất sắc.** Tách biệt hoàn toàn logic Validation ra một lớp riêng biệt. Controller sạch sẽ và gọn gàng. |

**Chốt giải pháp:** Giải pháp 2 (Class-Level Annotation) là lựa chọn tối ưu, đúng chuẩn Clean Code và Best Practice trong các hệ thống doanh nghiệp.