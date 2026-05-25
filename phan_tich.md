
### 1. Tránh tính toán chuỗi không cần thiết
- **Dùng `+`:** Chuỗi được nối (concatenate) **ngay lập tức** trước khi gọi phương thức `logger.info()`, bất kể cấp độ log có được bật hay không. Nếu log level hiện tại cao hơn INFO (VD: chỉ bật WARN/ERROR), công sức nối chuỗi vẫn bị lãng phí.
- **Dùng `{}`:** SLF4J chỉ thay thế tham số vào placeholder **sau khi** đã kiểm tra cấp độ log. Nếu log không được bật, các tham số `productId` và `qty` thậm chí còn không được chuyển thành chuỗi.

### 2. Giảm tạo đối tượng StringBuilder tạm thời
- Với `+`, Java compiler thường chuyển thành `new StringBuilder().append(a).append(b).toString()` - tạo ra object tạm, gây áp lực lên Garbage Collector (GC) khi có nhiều request.
- Với `{}`, không có object tạm nào được tạo để nối chuỗi.

### 3. An toàn với null và các kiểu dữ liệu phức tạp
- `+` dễ gây `NullPointerException` nếu biến là null (VD: `"SP: " + null` ra `"SP: null"` nhưng nếu là method call bên trong thì có thể throw NPE).
- `{}` an toàn hơn vì SLF4J xử lý null một cách nhất quán mà không làm gián đoạn luồng log.

## Kết luận:
Parameterized logging giúp hệ thống chạy nhanh hơn, đặc biệt ở môi trường Production khi log level được nâng lên WARN/ERROR để giảm tải I/O.