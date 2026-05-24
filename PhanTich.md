# Phân tích: Parameterized Logging

Sử dụng Parameterized {} tối ưu hơn dùng + vì:

- Khi dùng +, Java luôn tạo chuỗi mới ngay cả khi level log bị tắt.
- Parameterized {} chỉ ghép chuỗi khi thực sự cần ghi log → tiết kiệm CPU và bộ nhớ.
- Tránh lãng phí tài nguyên trong hệ thống lớn có nhiều log.