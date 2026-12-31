package com.tylers.common;

import java.util.Collections;
import java.util.List;

public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean last
) {
    public static <T> PageResponse<T> of(List<T> allItems, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = Math.max(size, 0);

        long totalElements = allItems.size();
        int totalPages = (int) Math.ceil((double) totalElements / safeSize);

        int fromIndex = safePage * safeSize;
        if(fromIndex >= totalElements)
            return new PageResponse<>(Collections.emptyList(),safePage,safeSize,totalElements,totalPages,true);

        int toIndex = (int) Math.min(fromIndex + safeSize, totalElements);
        List<T> slice = allItems.subList(fromIndex,toIndex);
        boolean isLast = safePage >= totalPages - 1;

        return new PageResponse<>(slice,safePage,safeSize,totalElements,totalPages,isLast);
    }
}
