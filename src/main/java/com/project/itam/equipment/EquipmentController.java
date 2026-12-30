package com.project.itam.equipment;

import com.project.itam.common.ApiResponse;
import com.project.itam.equipment.dto.EquipmentSearchRequest;
import com.project.itam.model.ModelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/equipment")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService equipmentService;
    private final ModelService modelService;

    // 장비 목록 조회
    @GetMapping
    public ApiResponse getEquipments(@Valid EquipmentSearchRequest search){
        return ApiResponse.ok(equipmentService.getEquipments(search));
    }

    // 모델 선택 목록
    @GetMapping("/model")
    public ApiResponse getModels(){
        return ApiResponse.ok(modelService.getModels(null, null));
    }

    // 장비 상세 조회
    @GetMapping("/{equipmentId}")
    public ApiResponse getEquipment(@PathVariable Long equipmentId){
        return ApiResponse.ok(equipmentService.getEquipment(equipmentId));
    }
}
