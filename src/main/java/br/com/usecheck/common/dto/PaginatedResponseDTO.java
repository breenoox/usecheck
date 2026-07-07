package br.com.usecheck.common.dto;

import java.util.List;

public record PaginatedResponseDTO<T>(
        List<T> items,
        int totalItems,
        int totalPages,
        int currentPage,
        int pageSize
) {
}
