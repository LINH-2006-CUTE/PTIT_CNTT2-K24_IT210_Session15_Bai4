package spring_boot.session15_it210_bai4.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring_boot.session15_it210_bai4.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public String handleUpdatePrice(String categoryName, double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            return "Lỗi: Phần trăm giảm giá không hợp lệ (phải từ 0-100)!";
        }
        if (!productRepository.existsByCategoryName(categoryName)) {
            return "Lỗi: Danh mục '" + categoryName + "' không tồn tại trong hệ thống.";
        }
        int count = productRepository.updatePriceByCategory(categoryName, discountPercentage);

        if (count > 0) {
            return "Thành công: Đã cập nhật giá cho " + count + " sản phẩm.";
        } else {
            return "Thông báo: Danh mục có tồn tại nhưng không có sản phẩm nào đang hoạt động (ACTIVE).";
        }
    }
}