package com.project.itam.equipment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class RepairHistory {
    private Long repairHistoryId;
    private LocalDate startDt;
    private LocalDate endDt;
    private String vendorNm;
    private Long repairCost;
}
