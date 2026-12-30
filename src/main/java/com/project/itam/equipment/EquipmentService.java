package com.project.itam.equipment;

import com.project.itam.common.BusinessException;
import com.project.itam.common.CommonErrorCode;
import com.project.itam.equipment.dto.EquipmentCreateRequest;
import com.project.itam.equipment.dto.EquipmentPageResponse;
import com.project.itam.equipment.dto.EquipmentResponse;
import com.project.itam.equipment.dto.EquipmentSearchRequest;
import com.project.itam.equipment.dto.EquipmentUpdateRequest;
import com.project.itam.model.ModelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentMapper equipmentMapper;
    private final ModelMapper modelMapper;

    // 장비 목록 조회
    // https://bori-note.tistory.com/99
    public EquipmentPageResponse getEquipments(EquipmentSearchRequest search){
        List<EquipmentResponse> list = equipmentMapper.getEquipments(search);
        int totalCount = equipmentMapper.countEquipments(search);
        int totalPage = (int) Math.ceil((double) totalCount / search.getSize());
        return new EquipmentPageResponse(list, totalPage);
    }

    // 장비 상세 조회
    public EquipmentResponse getEquipment(Long equipmentId){
        EquipmentResponse equipment = findEquipment(equipmentId);
        equipment.setComponents(equipmentMapper.getEquipmentComponents(equipmentId));
        equipment.setRentals(equipmentMapper.getRecentRentals(equipmentId));
        equipment.setRepairs(equipmentMapper.getRecentRepairs(equipmentId));
        return equipment;
    }

    // 자산번호 중복 확인
    public void checkAssetNo(String assetNo){
        int count = equipmentMapper.countByAssetNo(assetNo.trim());
        if(count > 0){
            throw new BusinessException(CommonErrorCode.DUPLICATE_ASSET_NO);
        }
    }

    // 장비 등록
    @Transactional
    public void createEquipment(EquipmentCreateRequest request, Long procUserId){
        checkAssetNo(request.getAssetNo());
        if(modelMapper.getModel(request.getModelId()) == null){
            throw new BusinessException(CommonErrorCode.MODEL_NOT_FOUND);
        }

        Equipment equipment = new Equipment();
        equipment.setModelId(request.getModelId());
        equipment.setEquipmentNm(request.getEquipmentNm().trim());
        equipment.setAssetNo(request.getAssetNo().trim());
        equipment.setCreateBy(procUserId);

        equipmentMapper.createEquipment(equipment);
        equipmentMapper.createEquipmentComponents(equipment);
    }

    // 장비 수정
    public void updateEquipment(Long equipmentId, EquipmentUpdateRequest request, Long procUserId){
        findEquipment(equipmentId);
        equipmentMapper.updateEquipment(equipmentId, request.getEquipmentNm().trim(), procUserId);
    }

    // 장비 폐기
    public void deleteEquipment(Long equipmentId, Long procUserId){
        EquipmentResponse equipment = findEquipment(equipmentId);
        if(!equipment.getStatusCd().equals("AVAILABLE")){
            throw new BusinessException(CommonErrorCode.EQUIPMENT_IN_USE);
        }
        equipmentMapper.deleteEquipment(equipmentId, procUserId);
    }

    // 장비가 없으면 에러
    private EquipmentResponse findEquipment(Long equipmentId){
        EquipmentResponse equipment = equipmentMapper.getEquipment(equipmentId);
        if(equipment == null){
            throw new BusinessException(CommonErrorCode.EQUIPMENT_NOT_FOUND);
        }
        return equipment;
    }
}
