package com.example.parcialdbp.dto;

import org.hibernate.query.Page;

import java.util.List;

public class PagedResponse<T> {
    private List<T> content;
    private Integer page;
    private Integer size;
    private Long totalElements;


}

//