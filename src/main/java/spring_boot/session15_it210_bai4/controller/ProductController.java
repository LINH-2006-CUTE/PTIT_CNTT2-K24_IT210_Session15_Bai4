package spring_boot.session15_it210_bai4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import spring_boot.session15_it210_bai4.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/update-price")
    public String showUpdateForm() {
        return "product-update";
    }

    @PostMapping("/update-price")
    public String updatePrice(
            @RequestParam String categoryName,
            @RequestParam double discountPercentage,
            Model model) {

        try {
            String message = productService.handleUpdatePrice(categoryName, discountPercentage);
            model.addAttribute("message", message);
            model.addAttribute("alertClass", message.contains("Thành công") ? "alert-success" : "alert-danger");

        } catch (Exception e) {
            model.addAttribute("message", e.getMessage());
            model.addAttribute("alertClass", "alert-danger");
        }

        return "product-update";
    }
}