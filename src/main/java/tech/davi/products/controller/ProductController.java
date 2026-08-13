package tech.davi.products.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.davi.products.controller.dto.ApiResponse;
import tech.davi.products.controller.dto.CreateProductDto;
import tech.davi.products.controller.dto.PaginationResponse;
import tech.davi.products.controller.dto.UpdateDto;
import tech.davi.products.entity.ProductEntity;
import tech.davi.products.service.ProductService;

import java.net.URI;

@RestController
@RequestMapping(path = "/products")
public class ProductController {


    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<Void> createProduct(@RequestBody CreateProductDto dto){

        var product = service.createProduct(dto);

        return ResponseEntity.created(URI.create("/products" + product.getProductId())).build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<ProductEntity>> listAll(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                                              @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                              @RequestParam(name = "orderBy", defaultValue = "desc") String orderBy,
                                                              @RequestParam(name = "name", required = false) String name,
                                                              @RequestParam(name = "sku", required = false) String sku){

        var pageResponse = service.findAll(page, pageSize, orderBy, name, sku);

        return ResponseEntity.ok(new ApiResponse<>(pageResponse.getContent(), new PaginationResponse(pageResponse.getNumber(), pageResponse.getSize(), pageResponse.getTotalElements(), pageResponse.getTotalPages())));

    }


    @GetMapping(path = "{productId}")
    public ResponseEntity<ProductEntity> findById(@PathVariable("productId") Long productId){

        var product = service.findById(productId);

        return product.isPresent() ?
                ResponseEntity.ok(product.get()):
                ResponseEntity.notFound().build();
    }


    @PutMapping(path = "{productId}")
    public ResponseEntity<Void> updateById(@PathVariable("productId") Long productId,
                                           @RequestBody UpdateDto dto){

        var product = service.updateById(productId, dto);

        return product.isPresent() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();

    }


    @DeleteMapping(path = "{productId}")
    public ResponseEntity<Void> deleteById(@PathVariable("productId") Long productId){

        var deleted = service.deleteById(productId);

        return deleted ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();

    }








}
