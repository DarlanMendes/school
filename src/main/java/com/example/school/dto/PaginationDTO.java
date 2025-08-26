package com.example.school.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaginationDTO<T> {
    private int page;
    private int size;
    private int total;
    private List<T> content;

    public PaginationDTO(int page, int size, int total, List<T> content) {
        this.content = content;
        this.page = page < 1 ? 1 : page;
        this.size = size < 1 ? 10 : size;
        this.total = total;

    }
}
