package tech.davi.products.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.davi.products.entity.ProductEntity;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {


    Page<ProductEntity> findByName(String name, PageRequest pageRequest);

    Page<ProductEntity> findBySku(String sku, PageRequest pageRequest);

    Page<ProductEntity> findByNameAndSku(String name, String sku, PageRequest pageRequest);



}
