package com.project.itam.rental;

import com.project.itam.equipment.dto.EquipmentResponse;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Rental {
    private Long rentalRequestId;
    private Long userId;
    private String userNm;
    private String deptNm;
    private LocalDate startDt;
    private LocalDate endDt;
    private String statusCd;
    private String rejectRsn;

    private List<EquipmentResponse> equipments;
}
