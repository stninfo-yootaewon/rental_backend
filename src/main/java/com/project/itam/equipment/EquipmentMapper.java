package com.project.itam.equipment;

import com.project.itam.equipment.dto.EquipmentResponse;
import com.project.itam.equipment.dto.EquipmentSearchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EquipmentMapper {
    List<EquipmentResponse> getEquipments(EquipmentSearchRequest search);

    int countEquipments(EquipmentSearchRequest search);

    EquipmentResponse getEquipment(@Param("equipmentId") Long equipmentId);

    List<EquipmentComponent> getEquipmentComponents(@Param("equipmentId") Long equipmentId);

    List<RecentRental> getRecentRentals(@Param("equipmentId") Long equipmentId);

    List<RepairHistory> getRecentRepairs(@Param("equipmentId") Long equipmentId);

    int countByAssetNo(@Param("assetNo") String assetNo);

    int countByModelId(@Param("modelId") Long modelId);

    void createEquipment(Equipment equipment);

    void createEquipmentComponents(Equipment equipment);

    void updateEquipment(@Param("equipmentId") Long equipmentId, @Param("equipmentNm") String equipmentNm, @Param("updateBy") Long updateBy);

    void deleteEquipment(@Param("equipmentId") Long equipmentId, @Param("updateBy") Long updateBy);
}
