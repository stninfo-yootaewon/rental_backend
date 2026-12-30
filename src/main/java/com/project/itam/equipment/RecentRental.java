package com.project.itam.equipment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class RecentRental {
    private Long rentalDetailsId;
    private String userNm;
    private LocalDate startDt;
    private LocalDate returnDt;
}
