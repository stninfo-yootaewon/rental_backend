package com.project.itam.model.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ModelRequest {

    @NotBlank(message = "모델명을 입력하세요.")
    @Size(max = 50, message = "모델명은 50자까지 입력할 수 있습니다.")
    private String modelNm;

    @NotNull(message = "카테고리를 선택하세요.")
    private Long categoryId;

    @Valid
    @NotNull(message = "구성품 목록이 올바르지 않습니다.")
    private List<ModelComponentRequest> components = new ArrayList<>();
}
