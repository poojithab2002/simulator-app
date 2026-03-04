package com.convergent.business.simulator.game.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuarterHistoryDto {
    private int simYear;
    private int quarter;
    private long revenue;
    private long netIncome;
    private long cashEnd;
    private int engineers;
    private int salesStaff;
    private long price;
    private int salaryPct;
    private int units;
}