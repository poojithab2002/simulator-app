package com.convergent.business.simulator.game.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "game_state")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GameState {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private long cash;

    @Column(nullable = false)
    private int engineers;

    @Column(nullable = false)
    private int salesStaff;

    @Column(nullable = false)
    private double quality;

    @Column(name = "sim_year", nullable = false)
    private int simYear;

    @Column(nullable = false)
    private int quarter;

    @Column(nullable = false)
    private boolean gameOver;

    @Column(nullable = false)
    private boolean win;

    @Column(nullable = false)
    private long cumulativeProfit;

    private long lastRevenue;
    private long lastNetIncome;
    private int lastUnits;
}