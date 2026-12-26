package com.project.itam.model.dto;

import com.project.itam.model.Model;
import com.project.itam.model.ModelComponent;
import lombok.Getter;

import java.util.List;

@Getter
public class ModelResponse {

    private Long modelId;
    private String modelNm;
    private Long categoryId;
    private String categoryNm;
    private List<ModelComponent> components;

    public ModelResponse(Model model, List<ModelComponent> components){
        this.modelId = model.getModelId();
        this.modelNm = model.getModelNm();
        this.categoryId = model.getCategoryId();
        this.categoryNm = model.getCategoryNm();
        this.components = components;
    }
}
