package com.project.itam.model;

import com.project.itam.common.BusinessException;
import com.project.itam.common.CommonErrorCode;
import com.project.itam.equipment.EquipmentMapper;
import com.project.itam.model.dto.ModelComponentRequest;
import com.project.itam.model.dto.ModelRequest;
import com.project.itam.model.dto.ModelResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelService {

    private final ModelMapper modelMapper;
    private final EquipmentMapper equipmentMapper;

    // 모델 목록 조회
    public List<ModelResponse> getModels(Long categoryId, String modelNm){
        List<ModelResponse> result = new ArrayList<>();
        List<Model> models = modelMapper.getModels(categoryId, modelNm);
        for(Model model : models){
            List<ModelComponent> components = modelMapper.getModelComponents(model.getModelId());
            result.add(new ModelResponse(model, components));
        }
        return result;
    }

    // 모델 상세 조회
    public ModelResponse getModel(Long modelId){
        Model model = modelMapper.getModel(modelId);
        if(model == null){
            throw new BusinessException(CommonErrorCode.MODEL_NOT_FOUND);
        }
        List<ModelComponent> components = modelMapper.getModelComponents(modelId);
        return new ModelResponse(model, components);
    }

    // 모델 등록
    @Transactional
    public void createModel(ModelRequest modelRequest, Long procUserId){
        Model model = new Model();
        model.setModelNm(modelRequest.getModelNm());
        model.setCategoryId(modelRequest.getCategoryId());
        model.setCreateBy(procUserId);
        modelMapper.createModel(model);
        saveComponents(model.getModelId(), modelRequest.getComponents());
    }

    // 모델 수정
    @Transactional
    public void updateModel(Long modelId, ModelRequest modelRequest, Long procUserId){
        Model model = modelMapper.getModel(modelId);
        if(model == null){
            throw new BusinessException(CommonErrorCode.MODEL_NOT_FOUND);
        }
        model.setModelNm(modelRequest.getModelNm());
        model.setCategoryId(modelRequest.getCategoryId());
        model.setUpdateBy(procUserId);
        modelMapper.updateModel(model);
        modelMapper.deleteModelComponents(modelId);
        saveComponents(modelId, modelRequest.getComponents());
    }

    // 구성품 저장
    private void saveComponents(Long modelId, List<ModelComponentRequest> components){
        for(ModelComponentRequest component : components){
            ModelComponent modelComponent = new ModelComponent();
            modelComponent.setModelId(modelId);
            modelComponent.setModelComponentsNm(component.getModelComponentsNm());
            modelComponent.setModelComponentsCnt(component.getModelComponentsCnt());
            modelMapper.createModelComponent(modelComponent);
        }
    }

    // 모델 삭제
    @Transactional
    public void deleteModel(Long modelId){
        Model model = modelMapper.getModel(modelId);
        if(model == null){
            throw new BusinessException(CommonErrorCode.MODEL_NOT_FOUND);
        }
        if(equipmentMapper.countByModelId(modelId) > 0){
            throw new BusinessException(CommonErrorCode.MODEL_IN_USE);
        }
        modelMapper.deleteModelComponents(modelId);
        modelMapper.deleteModel(modelId);
    }
}
