package com.project.itam.category.dto;

import com.project.itam.category.Category;
import lombok.Getter;

@Getter
public class CategoryResponse {

    private Long categoryId;
    private String categoryNm;

    public CategoryResponse(Category category){
        this.categoryNm=category.getCategoryNm();
        this.categoryId=category.getCategoryId();
    }
}
