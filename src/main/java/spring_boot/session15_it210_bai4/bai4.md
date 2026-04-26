PHẦN A: PHÂN TÍCH & ĐỀ XUẤT GIẢI PHÁP

1. Phân tích I/O
   Input: categoryName (Tên danh mục), discountPercentage (Phần trăm giảm giá).
   Output: Thông báo cập nhật thành công (số lượng sản phẩm) hoặc ném lỗi nếu dữ liệu không hợp lệ
2. Đề xuất 2 giải pháp Spring Data JPA
   Giải pháp 1: Dùng findByCategoryAndStatus lấy toàn bộ List 50.000 entity lên bộ nhớ (RAM), dùng vòng lặp For/Stream
   để set lại giá mới, sau đó dựa vào cơ chế Dirty Checking hoặc gọi hàm saveAll()
   -> Java gọi lên Database để lấy toàn bộ 50.000 thực thể sản phẩm đổ vào bộ nhớ RAM. Sau đó, chương trình dùng một
   vòng lặp (for-each hoặc stream) để duyệt qua từng sản phẩm, tính toán lại giá mới và dùng hàm setPrice(). Cuối cùng,
   khi kết thúc giao dịch (Transaction), Hibernate sẽ tự động so sánh sự thay đổi và gửi hàng loạt lệnh Update xuống
   Database.
   Giải pháp 2: Viết một hàm Custom Query với Annotation @Modifying và @Query (dùng JPQL) để thực thi câu lệnh
   UPDATE trực tiếp xuống Database
   -> Thay vì kéo dữ liệu lên Java, chúng ta viết một câu lệnh SQL Update duy nhất (sử dụng ngôn ngữ JPQL) và ra lệnh
   cho Database tự thực hiện việc tính toán giảm giá ngay tại chỗ.

