package uk.ac.westminster.products_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;
    @RestController
    @RequestMapping("/products")
    public class ProductController {

        private final ProductService productService;

        public ProductController(ProductService productService){
            this.productService = productService;
        }

        @GetMapping("/products")
        public List<Product> getAllProducts() {
            return productService.getAllProduct();
        }
        public Product getProductById(@PathVariable Long id) {
            return productService.getProductById(id).orElse(null);
        }

        @PostMapping("/products")
        public Product addProduct(@RequestBody DigitalProduct product) {
            return productService.addProduct(product);
        }
//        THIS IS A TEMPORARY FIX DO NOT BE ALARMED

        @DeleteMapping("/products/{id}")
        public void deleteProduct(@PathVariable Long id) {
            productService.deleteProduct(id);
        }

        @GetMapping ("/product/search")
        public List<Product> search (@RequestParam String name){
            return productService.findByName(name);
        }

        @GetMapping("/prducts/summaries")
        public List<String> getSummaries(){
            return productService.getAllSummaries();
        }








    }

