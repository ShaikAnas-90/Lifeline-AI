package com.lifelineai.common;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "Page Response",
        description = "Standard pagination response."
)
public class PageResponse<T> {

    @Schema(description = "Current page number", example = "0")
    private int page;

    @Schema(description = "Number of records per page", example = "10")
    private int size;

    @Schema(description = "Total number of records", example = "125")
    private long totalElements;

    @Schema(description = "Total number of pages", example = "13")
    private int totalPages;

    @Schema(description = "Whether this is the first page", example = "true")
    private boolean first;

    @Schema(description = "Whether this is the last page", example = "false")
    private boolean last;

    @Schema(description = "Page content")
    private List<T> content;

    public PageResponse() {
    }

    public PageResponse(
            int page,
            int size,
            long totalElements,
            int totalPages,
            boolean first,
            boolean last,
            List<T> content) {

        this.page = page;
        this.size = size;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.first = first;
        this.last = last;
        this.content = content;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }

    public List<T> getContent() {
        return content;
    }

    public void setContent(List<T> content) {
        this.content = content;
    }
}