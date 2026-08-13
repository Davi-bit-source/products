package tech.davi.products.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import tech.davi.products.controller.dto.CreateProductDto;
import tech.davi.products.controller.dto.UpdateDto;
import tech.davi.products.entity.ProductEntity;
import tech.davi.products.repository.ProductRepository;

import java.util.Optional;

import static java.util.Objects.isNull;
import static org.springframework.util.StringUtils.hasText;

@Service
public class ProductService {


    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }



    public ProductEntity createProduct(CreateProductDto dto){


        var entity = new ProductEntity();

        entity.setName(dto.name());
        entity.setDescription(dto.description());
        entity.setSku(dto.sku());
        entity.setPrice(dto.price());
        entity.setQuantity(dto.quantity());
        entity.setCategory(dto.category());

        return repository.save(entity);

    }


    public Page<ProductEntity> findAll(Integer page, Integer pageSize, String orderBy, String name, String sku){

        var direction = Sort.Direction.DESC;

        if (orderBy.equalsIgnoreCase("asc")){
            direction = Sort.Direction.ASC;
        }

        var pageRequest = PageRequest.of(page, pageSize, direction, "createdAt");

        if (hasText(name) && hasText(sku)){
            return repository.findByNameAndSku(name, sku, pageRequest);
        }

        if (hasText(name)){
            return repository.findByName(name, pageRequest);
        }

        if (hasText(sku)){
            return repository.findBySku(sku, pageRequest);
        }

        return repository.findAll(pageRequest);

    }

    public Optional<ProductEntity> findById(Long productId){

        return repository.findById(productId);
    }

    public Optional<ProductEntity> updateById(Long productId, UpdateDto dto){

        var product = repository.findById(productId);

        update(dto, product);

        return product;
    }

    private void update(UpdateDto dto, Optional<ProductEntity> product) {
        if (product.isPresent()){

            if (hasText(dto.name())){
                product.get().setName(dto.name());
            }

            if (hasText(dto.description())){
                product.get().setDescription(dto.description());
            }

            if (hasText(dto.sku())){
                product.get().setSku(dto.sku());
            }

            if (!isNull(dto.price())){
                product.get().setPrice(dto.price());
            }

            if (!isNull(dto.quantity())){
                product.get().setQuantity(dto.quantity());
            }

            if (hasText(dto.category())){
                product.get().setCategory(dto.category());
            }

            repository.save(product.get());
        }
    }



    public boolean deleteById(Long productId){


        var exist = repository.existsById(productId);

        if (exist){
            repository.deleteById(productId);
        }

        return exist;

    }
}
