package com.project.itam.equipment.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipmentSearchRequest {

    private Long categoryId;
    private Long modelId;
    private String statusCd;
    private String equipmentNm;
    private String sort;

    @Min(value = 1, message = "페이지는 1 이상이어야 합니다.")
    private int page = 1;

    // 한 페이지에 보여줄 개수
    private final int size = 10;

    // 건너뛸 개수 (1페이지: 0, 2페이지: 10)
    public int getOffset() {
        return (page - 1) * size;
    }
}
