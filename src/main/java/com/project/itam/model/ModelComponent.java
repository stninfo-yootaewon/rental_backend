package com.project.itam.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ModelComponent {
    private Long modelComponentsId;
    private Long modelId;
    private String modelComponentsNm;
    private int modelComponentsCnt;
}
