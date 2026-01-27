package co.epvtecnologia.bloge.controller;

import co.epvtecnologia.bloge.entity.BlogPost;
import co.epvtecnologia.bloge.entity.Product;
import co.epvtecnologia.bloge.repository.BlogPostRepository;
import co.epvtecnologia.bloge.repository.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/public")
public class PublicController {
    private final ProductRepository productRepo;
    private final BlogPostRepository blogRepo;

    public PublicController(ProductRepository p, BlogPostRepository b) {
        this.productRepo = p;
        this.blogRepo = b;
    }

    @GetMapping("/products")
    public List<Product> products() {
        return productRepo.findAll();
    }

    @GetMapping("/posts")
    public List<BlogPost> posts() {
        return blogRepo.findAll();
    }

}
