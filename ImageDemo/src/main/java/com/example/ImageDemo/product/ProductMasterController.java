package com.example.ImageDemo.product;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
public class ProductMasterController {

    @Autowired
    private ProductMasterRepository productMasterRepository;


    @GetMapping("/form")
    public String getForm(){
        return "add-product";
    }


    @PostMapping("/save/product")
    public String saveProduct(
            @RequestParam String productName,
            @RequestParam MultipartFile image)

            throws IOException {

        ProductMaster product = new ProductMaster();
        product.setProductName(productName);
        product.setImage(image.getBytes());

        productMasterRepository.save(product);

        return "redirect:/form";
    }

    @GetMapping("/products")
    public String products(Model model, HttpSession session) {

        List<ProductMaster> productList=productMasterRepository.findAll();
        String username = (String)session.getAttribute("username");
        model.addAttribute("products", productList);
        model.addAttribute("username","Hey! "+ username);
        return "products";
    }

    @GetMapping("/image/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {

        ProductMaster product = productMasterRepository.findById(id).orElseThrow();

        byte [] imageData = product.getImage();

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(imageData);
    }
}
