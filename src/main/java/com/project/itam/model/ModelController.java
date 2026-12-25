package com.project.itam.model;

import com.project.itam.config.ApiResponse;
import com.project.itam.model.dto.ModelRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/model")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    // 모델 목록 조회
    @GetMapping
    public ApiResponse getModels(@RequestParam(required = false) Long categoryId, @RequestParam(required = false) String modelNm){
        return ApiResponse.ok(modelService.getModels(categoryId, modelNm));
    }

    // 모델 상세 조회
    @GetMapping("/{modelId}")
    public ApiResponse getModel(@PathVariable Long modelId){
        return ApiResponse.ok(modelService.getModel(modelId));
    }

    // 모델 등록
    @PostMapping("/create")
    public ApiResponse createModel(@Valid @RequestBody ModelRequest modelRequest, @SessionAttribute("userId") Long procUserId){
        modelService.createModel(modelRequest, procUserId);
        return ApiResponse.ok("모델 생성 완료");
    }

    // 모델 수정
    @PostMapping("/update/{modelId}")
    public ApiResponse updateModel(@PathVariable Long modelId, @Valid @RequestBody ModelRequest modelRequest, @SessionAttribute("userId") Long procUserId){
        modelService.updateModel(modelId, modelRequest, procUserId);
        return ApiResponse.ok("모델 수정 완료");
    }

    // 모델 삭제
    @PostMapping("/delete/{modelId}")
    public ApiResponse deleteModel(@PathVariable Long modelId){
        modelService.deleteModel(modelId);
        return ApiResponse.ok("모델 삭제 완료");
    }
}
