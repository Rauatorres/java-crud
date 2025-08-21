package com.api.crud2.product;

import com.api.crud2.product.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping(path = "/product")
public class ProductController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping(path = "/all")
    public @ResponseBody Iterable<Product> getAll(){
        return productRepository.findAll();
    }

    @GetMapping(path = "/{id}")
    public @ResponseBody Optional<Product> getProduct(@PathVariable int id){
        return productRepository.findById(id);
    }

    @PostMapping(path = "/add")
    public @ResponseBody String addProduct(@RequestParam String name, @RequestParam double price){
        Product newProduct = new Product();
        newProduct.setName(name);
        newProduct.setPrice(price);
        productRepository.save(newProduct);
        return "Produto cadastrado com sucesso!";
    }

    @DeleteMapping(path = "/{id}")
    public @ResponseBody String deleteProduct(@PathVariable int id){
        productRepository.deleteById(id);
        return "Produto excluído com sucesso!";
    }

    @PutMapping(path = "/{id}")
    public @ResponseBody String updateProduct(@PathVariable int id, @RequestParam String name, @RequestParam double price){
        productRepository.findById(id).map(product -> {
            product.setName(name);
            product.setPrice(price);
            return productRepository.save(product);
        });
        return "Produto editado com sucesso!";
    }
}

