package com.project.itam.rental.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class RentalCreateRequest {

    @NotNull(message = "대여 시작일을 입력하세요.")
    private LocalDate startDt;

    @NotNull(message = "대여 종료일을 입력하세요.")
    private LocalDate endDt;

    @NotEmpty(message = "장비를 선택하세요.")
    @Size(max = 5, message = "장비는 최대 5대까지 신청할 수 있습니다.")
    private List<Long> equipmentIds;
}
