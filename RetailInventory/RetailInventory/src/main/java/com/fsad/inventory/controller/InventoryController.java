package com.fsad.inventory.controller;

import com.fsad.inventory.entity.Product;
import com.fsad.inventory.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * InventoryController - Web UI using Thymeleaf
 * Access at: http://localhost:8080/
 */
@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private ProductService productService;

    // Home: list all products
    @GetMapping({"", "/"})
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("product", new Product());
        return "inventory";
    }

    // Save new product (form submit)
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        productService.addProduct(product);
        return "redirect:/inventory";
    }

    // Edit form
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            model.addAttribute("product", product.get());
            model.addAttribute("products", productService.getAllProducts());
            model.addAttribute("editMode", true);
        }
        return "inventory";
    }

    // Update product
    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute Product product) {
        productService.updateProduct(id, product);
        return "redirect:/inventory";
    }

    // Delete product
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/inventory";
    }
}
