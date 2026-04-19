* Phần 1 - Phân tích & Đề xuất đa giải pháp:
Đưa ra 2 giải pháp để mang dữ liệu xuyên suốt 3 trang HTML:
Giải pháp 1: Dùng thẻ <input type="hidden"> của HTML ở giao diện Thymeleaf (Đẩy data qua lại giữa Client và Server).
Giải pháp 2: Dùng Annotation @SessionAttributes gắn trên Controller của Spring (Giữ data ở Server).
* Phần 2 - So sánh & Lựa chọn: Lập bảng so sánh 2 giải pháp trên về các tiêu chí: Khả năng bảo mật (Khách có F12 sửa HTML được không?), Độ phức tạp khi code, và Rủi ro phình bộ nhớ Server. Chốt giải pháp an toàn nhất.