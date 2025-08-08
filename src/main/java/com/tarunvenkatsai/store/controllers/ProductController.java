package com.tarunvenkatsai.store.controllers;

import com.tarunvenkatsai.store.dtos.ProductDto;
import com.tarunvenkatsai.store.entities.Product;
import com.tarunvenkatsai.store.mappers.ProductMapper;
import com.tarunvenkatsai.store.repositories.CategoryRepository;
import com.tarunvenkatsai.store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    @GetMapping
    public Iterable<ProductDto> getAllProducts(@RequestParam(required = false,name = "categoryId",defaultValue = "") Byte categoryId){
        List<Product> products;
        if(categoryId != null) {
            products = productRepository.findByCategoryId(categoryId);
        }
        else {
            products = productRepository.findAllWithCategory();
        }

        return products
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(
            @RequestBody ProductDto productDto,
            UriComponentsBuilder builder){
        var category = categoryRepository.findById(productDto.getCategory_id()).orElse(null);
        if(category == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

       var product = productMapper.toEntity(productDto);
        product.setCategory(category);
       productRepository.save(product);
       productDto.setId(product.getId());

       var uri = builder.path("/products/{id}").buildAndExpand(product.getId()).toUri();

       return ResponseEntity.created(uri).body(productDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto){
        var category = categoryRepository.findById(productDto.getCategory_id()).orElse(null);
        if(category == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        var product = productRepository.findById(id).orElse(null);
        if(product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        productMapper.update(productDto, product);
        product.setCategory(category);
        productRepository.save(product);
        productDto.setId(product.getId());

        return ResponseEntity.ok(productDto);

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        var product = productRepository.findById(id).orElse(null);
        if(product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        productRepository.delete(product);

        return ResponseEntity.noContent().build();
    }

}
