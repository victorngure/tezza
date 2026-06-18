package com.mwananchigo.communicationservice.shared.pagination;

import org.springframework.data.domain.Page;

public class PaginatorUtil {
    public static <T> PagedResponse<T> toPagedResponse(Page<T> page) {
        return new PagedResponse<>(
            page.getContent(),
            page.getNumber(),
            page.getSize(),
            page.getTotalElements(),
            page.getTotalPages(),
            page.isLast()
        );
    }
}
