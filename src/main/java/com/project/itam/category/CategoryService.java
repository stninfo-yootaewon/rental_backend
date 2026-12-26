package com.project.itam.category;

import com.project.itam.category.dto.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;

    public List<CategoryResponse> getCategory(){
        List<CategoryResponse> result = new ArrayList<>();
        for(Category category : categoryMapper.getCategory()){
            result.add(new CategoryResponse(category));
        }
        return result;
    }
}
