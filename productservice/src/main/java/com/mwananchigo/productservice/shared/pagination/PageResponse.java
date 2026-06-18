package com.mwananchigo.productservice.shared.pagination;


import java.util.List;

public interface PageResponse<T> {
    long getTotalItems();
    long getTotalPages();
    int getPage();
    int getSize();
    List<T> getContent();
}
