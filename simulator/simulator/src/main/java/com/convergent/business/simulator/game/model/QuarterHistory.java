package com.convergent.business.simulator.game.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "quarter_history")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuarterHistory {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(name = "sim_year", nullable = false)
    private int simYear;

    @Column(nullable = false)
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