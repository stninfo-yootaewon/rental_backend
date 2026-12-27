package com.project.itam.equipment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipmentUpdateRequest {

    @NotBlank(message = "장비명을 입력하세요.")
    @Size(max = 100, message = "장비명은 100자까지 입력할 수 있습니다.")
    private String equipmentNm;
}
