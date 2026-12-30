package com.project.itam.equipment.dto;

import com.project.itam.equipment.EquipmentComponent;
import com.project.itam.equipment.RecentRental;
import com.project.itam.equipment.RepairHistory;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EquipmentResponse {
    private Long equipmentId;
    private String assetNo;
    private String equipmentNm;
    private String modelNm;
    private String categoryNm;
    private String statusCd;
    private String renter;

    private List<EquipmentComponent> components;
    private List<RecentRental> rentals;
    private List<RepairHistory> repairs;
}
