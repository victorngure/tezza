package com.mwananchigo.communicationservice.shared.pagination;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class PageResponseImpl<PageItems> implements PageResponse<PageItems> {
    private final long totalItems;
    private final long totalPages;
    private final int page;
    private final int size;
    private final List<PageItems> content;

    public PageResponseImpl(Page<PageItems> page) {
        this.totalItems = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        Pageable pageable = page.getPageable();
        this.page = pageable.getPageNumber();
        this.size = pageable.getPageSize();
        this.content = page.getContent();
    }

    @Override
    public long getTotalItems() {
        return totalItems;
    }

    @Override
    public long getTotalPages() {
        return totalPages;
    }

    @Override
    public int getPage() {
        return page;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public List<PageItems> getContent() {
        return content;
    }
}
