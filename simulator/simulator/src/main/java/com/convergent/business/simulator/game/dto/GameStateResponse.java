package com.convergent.business.simulator.game.dto;

import lombok.*;

import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameStateResponse {
    private long cash;
    private int engineers;
    private int salesStaff;
    private double quality;
    private int simYear;
    private int quarter;

    private boolean gameOver;
    private boolean win;
    private long cumulativeProfit;

    private long lastRevenue;
    private long lastNetIncome;
    private int lastUnits;

    private List<QuarterHistoryDto> last4;
}