package tech.davi.products.controller.dto;

import java.math.BigDecimal;

public record UpdateDto(String name, String description, String sku, BigDecimal price, Integer quantity, String category) {
}
