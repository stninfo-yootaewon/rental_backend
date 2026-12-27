package com.project.itam.equipment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Equipment {
    private Long equipmentId;
    private String assetNo;
    private String equipmentNm;
    private Long modelId;
    private Long createBy;
}
