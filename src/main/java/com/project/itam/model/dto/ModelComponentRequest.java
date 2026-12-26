package com.project.itam.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModelComponentRequest {

    @NotBlank(message = "구성품명을 입력하세요.")
    @Size(max = 50, message = "구성품명은 50자까지 입력할 수 있습니다.")
    private String modelComponentsNm;

    @Min(value = 1, message = "수량은 1개 이상이어야 합니다.")
    private int modelComponentsCnt;
}
