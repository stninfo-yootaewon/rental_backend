package com.project.itam.model;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ModelMapper {
    List<Model> getModels(@Param("categoryId") Long categoryId, @Param("modelNm") String modelNm);

    Model getModel(@Param("modelId") Long modelId);

    List<ModelComponent> getModelComponents(@Param("modelId") Long modelId);

    void createModel(Model model);

    void createModelComponent(ModelComponent modelComponent);

    void updateModel(Model model);

    void deleteModel(@Param("modelId") Long modelId);

    void deleteModelComponents(@Param("modelId") Long modelId);
}
