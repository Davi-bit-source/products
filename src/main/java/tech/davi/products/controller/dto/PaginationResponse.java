package tech.davi.products.controller.dto;

public record PaginationResponse(Integer page, Integer pageSize, Long totalElements, Integer totalPages) {
}
