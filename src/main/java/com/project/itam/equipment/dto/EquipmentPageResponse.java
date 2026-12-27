package com.project.itam.equipment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class EquipmentPageResponse {
    private List<EquipmentResponse> list;
    private int totalPage;
}
