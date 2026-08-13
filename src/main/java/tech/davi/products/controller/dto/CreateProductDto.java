package tech.davi.products.controller.dto;

import java.math.BigDecimal;

public record CreateProductDto(String name, String description, String sku, BigDecimal price, Integer quantity, String category) {
}
