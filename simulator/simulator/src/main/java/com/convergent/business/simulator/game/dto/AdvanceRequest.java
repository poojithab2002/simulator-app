package com.convergent.business.simulator.game.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdvanceRequest {
    private long price;
    private int hireEngineers;
    private int hireSales;

    @Builder.Default
    private int salaryPct = 100;
}