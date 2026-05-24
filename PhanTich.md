## 1. Vấn đề khi dùng +
- Mỗi lần dùng `+` để nối chuỗi, Java sẽ tạo ra **nhiều đối tượng String** mới (vì String immutable).
- Ngay cả khi level log đó bị tắt (ví dụ: debug), JVM vẫn phải thực hiện phép cộng chuỗi trước khi gọi `logger.debug(...)`.
- Lãng phí CPU và bộ nhớ, đặc biệt khi có hàng trăm log trong hệ thống lớn.

## 2. Lợi ích của Parameterized Logging `{}`
- Logger chỉ **xây dựng chuỗi cuối cùng khi level log được bật**.
- Nếu level log bị tắt (ví dụ INFO chỉ log ở production), thì **không tạo chuỗi nào cả** → tiết kiệm tài nguyên rất lớn.
- Code sạch hơn, dễ đọc, tránh lỗi copy-paste.

## Kết luận
Sử dụng `{}` + `@Slf4j` là best practice trong Spring Boot để vừa **DRY** (không lặp code khai báo Logger) vừa **tối ưu hiệu năng**.