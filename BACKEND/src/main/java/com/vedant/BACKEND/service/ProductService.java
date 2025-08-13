package com.vedant.BACKEND.service;


import com.vedant.BACKEND.model.Product;
import com.vedant.BACKEND.repository.ProductRepo;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class ProductService {


    @Autowired
    private ProductRepo repo;

    @Autowired
    private Cloudinary cloudinary;

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        // Upload image to Cloudinary
        if (imageFile != null && !imageFile.isEmpty()) {
            Map<String, Object> options = ObjectUtils.asMap("folder", "ecommerce");
            Map<String, Object> uploadResult = cloudinary.uploader().upload(imageFile.getBytes(), options);
            String imageUrl = (String) uploadResult.get("secure_url");
            product.setImageUrl(imageUrl);
        }
        return repo.save(product);
    }


    public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
        Product existingProduct = getProductById(id);
        if (existingProduct == null) {
            return null;
        }
        if (imageFile != null && !imageFile.isEmpty()) {
            // Upload new image and set new URL
            Map<String, Object> options = ObjectUtils.asMap("folder", "ecommerce");
            Map<String, Object> uploadResult = cloudinary.uploader().upload(imageFile.getBytes(), options);
            String imageUrl = (String) uploadResult.get("secure_url");
            product.setImageUrl(imageUrl);
        } else {
            // No new image, keep the old URL
            product.setImageUrl(existingProduct.getImageUrl());
        }
        return repo.save(product);
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return repo.searchProducts(keyword);
    }
}
