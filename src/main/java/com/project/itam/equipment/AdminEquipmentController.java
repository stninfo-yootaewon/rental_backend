package com.project.itam.equipment;

import com.project.itam.config.ApiResponse;
import com.project.itam.equipment.dto.EquipmentCreateRequest;
import com.project.itam.equipment.dto.EquipmentUpdateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/equipment")
@RequiredArgsConstructor
public class AdminEquipmentController {

    private final EquipmentService equipmentService;

    // 자산번호 중복 확인
    @GetMapping("/check")
    public ApiResponse checkAssetNo(@RequestParam String assetNo){
        equipmentService.checkAssetNo(assetNo);
        return ApiResponse.ok("사용할 수 있는 자산번호입니다.");
    }

    // 장비 등록
    @PostMapping("/create")
    public ApiResponse createEquipment(@Valid @RequestBody EquipmentCreateRequest request, @SessionAttribute("userId") Long procUserId){
        equipmentService.createEquipment(request, procUserId);
        return ApiResponse.ok("장비 등록 완료");
    }

    // 장비 수정
    @PostMapping("/update/{equipmentId}")
    public ApiResponse updateEquipment(@PathVariable Long equipmentId, @Valid @RequestBody EquipmentUpdateRequest request, @SessionAttribute("userId") Long procUserId){
        equipmentService.updateEquipment(equipmentId, request, procUserId);
        return ApiResponse.ok("장비 수정 완료");
    }

    // 장비 폐기
    @PostMapping("/delete/{equipmentId}")
    public ApiResponse deleteEquipment(@PathVariable Long equipmentId, @SessionAttribute("userId") Long procUserId){
        equipmentService.deleteEquipment(equipmentId, procUserId);
        return ApiResponse.ok("장비 폐기 완료");
    }
}
