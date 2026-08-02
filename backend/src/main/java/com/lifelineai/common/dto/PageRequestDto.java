package com.lifelineai.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Schema(
        name = "Page Request",
        description = "Standard pagination and sorting request."
)
public class PageRequestDto {

    @Schema(
            description = "Page number (starts from 0)",
            example = "0"
    )
    @Min(0)
    private int page = 0;

    @Schema(
            description = "Number of records per page",
            example = "10"
    )
    @Min(1)
    @Max(100)
    private int size = 10;

    @Schema(
            description = "Field used for sorting",
            example = "fullName"
    )
    private String sortBy = "fullName";

    @Schema(
            description = "Sorting direction",
            example = "ASC",
            allowableValues = {"ASC", "DESC"}
    )
    private String sortDirection = "ASC";

    public PageRequestDto() {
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

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }
}