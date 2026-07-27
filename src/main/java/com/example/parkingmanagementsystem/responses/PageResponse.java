package com.example.parkingmanagementsystem.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    private List<T> items;

    private Integer page;

    private Integer size;

    private Long totalItems;

    private Integer totalPages;

    private Boolean isLast;
}