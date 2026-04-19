* Phần 1 - Phân tích & Đề xuất đa giải pháp:
Đưa ra 2 giải pháp để mang dữ liệu xuyên suốt 3 trang HTML:
Giải pháp 1: Dùng thẻ <input type="hidden"> của HTML ở giao diện Thymeleaf (Đẩy data qua lại giữa Client và Server).
* -> Mỗi khi qua bước mới, Server gửi lại toàn bộ dữ liệu cũ vào các thẻ ẩn trong Form mới. Khi User bấm "Tiếp", Client lại gửi ngược tất cả lên Server
Giải pháp 2: Dùng Annotation @SessionAttributes gắn trên Controller của Spring (Giữ data ở Server).
* -> Spring sẽ tự động lưu đối tượng Model vào HttpSession. Dữ liệu nằm yên trên Server, các trang chỉ việc lấy ra dùng mà không cần truyền đi truyền lại qua HTTP Request
  * Phần 2 - So sánh & Lựa chọn: Lập bảng so sánh 2 giải pháp trên về các tiêu chí: Khả năng bảo mật (Khách có F12 sửa HTML được không?), Độ phức tạp khi code, và Rủi ro phình bộ nhớ Server

                                            | Bảo mật | Độ phức tạp                                         | Rủi ro bộ nhớ
  Giải pháp 1 (Hidden Input)                | Kém     |Cao. Phải viết rất nhiều thẻ ẩn ở mọi trang HTML     | Không. Dữ liệu nằm ở máy khách|
  Giải pháp 2 (@SessionAttributes)          |Tốt      |Thấp. Spring tự động quản lý, code Java sạch sẽ hơn  |Có. Nếu khách bỏ dở form, dữ liệu rác vẫn nằm trên RAM Server|
-> Chọn Giải pháp 2