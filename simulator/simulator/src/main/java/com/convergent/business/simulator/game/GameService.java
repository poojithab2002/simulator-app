package com.convergent.business.simulator.game;

import com.convergent.business.simulator.game.dto.*;
import com.convergent.business.simulator.game.model.*;
import com.convergent.business.simulator.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameStateRepository gameStateRepo;
    private final QuarterHistoryRepository historyRepo;

    @Transactional
    public GameStateResponse getOrCreateState(Long userId) {
        GameState s = gameStateRepo.findByUserId(userId).orElseGet(() -> gameStateRepo.save(initialState(userId)));
        return toResponse(s, last4(userId));
    }

    @Transactional
    public GameStateResponse advance(Long userId, AdvanceRequest req) {
        GameState s = gameStateRepo.findByUserId(userId).orElseGet(() -> gameStateRepo.save(initialState(userId)));

        if (s.isGameOver()) {
            return toResponse(s, last4(userId));
        }

        int hireEng = Math.max(0, req.getHireEngineers());
        int hireSales = Math.max(0, req.getHireSales());
        int totalHires = hireEng + hireSales;

        s.setEngineers(s.getEngineers() + hireEng);
        s.setSalesStaff(s.getSalesStaff() + hireSales);

        long hireCost = totalHires * 5_000L;
        s.setCash(s.getCash() - hireCost);

        int salaryPct = req.getSalaryPct() <= 0 ? 100 : req.getSalaryPct();
        double salaryCostPerPerson = (salaryPct / 100.0) * 30_000.0;

        s.setQuality(Math.min(100.0, s.getQuality() + s.getEngineers() * 0.5));

        long price = Math.max(0L, req.getPrice());
        double demand = Math.max(0.0, s.getQuality() * 10.0 - price * 0.0001);
        int units = (int) (demand * s.getSalesStaff() * 0.5);

        long revenue = price * (long) units;
        long payroll = Math.round(salaryCostPerPerson * (s.getEngineers() + s.getSalesStaff()));
        long netIncome = revenue - payroll;

        long cashEnd = s.getCash() + netIncome;
        s.setCash(cashEnd);

        s.setLastRevenue(revenue);
        s.setLastNetIncome(netIncome);
        s.setLastUnits(units);
        s.setCumulativeProfit(s.getCumulativeProfit() + netIncome);

        historyRepo.save(QuarterHistory.builder()
                .userId(userId)
                .simYear(s.getSimYear())
                .quarter(s.getQuarter())
                .revenue(revenue)
                .netIncome(netIncome)
                .cashEnd(cashEnd)
                .engineers(s.getEngineers())
                .salesStaff(s.getSalesStaff())
                .price(price)
                .salaryPct(salaryPct)
                .units(units)
                .build());

        // advance quarter/year
        int nextQ = s.getQuarter() + 1;
        int nextY = s.getSimYear();
        if (nextQ > 4) { nextQ = 1; nextY++; }
        s.setQuarter(nextQ);
        s.setSimYear(nextY);

        // minimal win/lose
        if (s.getCash() <= 0) {
            s.setGameOver(true);
            s.setWin(false);
        } else if (s.getSimYear() >= 10) {
            s.setGameOver(true);
            s.setWin(true);
        }

        gameStateRepo.save(s);
        return toResponse(s, last4(userId));
    }

    private GameState initialState(Long userId) {
        return GameState.builder()
                .userId(userId)
                .cash(1_000_000L)
                .engineers(4)
                .salesStaff(2)
                .quality(50.0)
                .simYear(1)
                .quarter(1)
                .gameOver(false)
                .win(false)
                .cumulativeProfit(0L)
                .lastRevenue(0L)
                .lastNetIncome(0L)
                .lastUnits(0)
                .build();
    }

    private List<QuarterHistoryDto> last4(Long userId) {
        return historyRepo.findByUserIdOrderBySimYearDescQuarterDesc(userId, PageRequest.of(0, 4))
                .stream()
                .map(h -> QuarterHistoryDto.builder()
                        .simYear(h.getSimYear())
                        .quarter(h.getQuarter())
                        .revenue(h.getRevenue())
                        .netIncome(h.getNetIncome())
                        .cashEnd(h.getCashEnd())
                        .engineers(h.getEngineers())
                        .salesStaff(h.getSalesStaff())
                        .price(h.getPrice())
                        .salaryPct(h.getSalaryPct())
                        .units(h.getUnits())
                        .build())
                .toList();
    }

    private GameStateResponse toResponse(GameState s, List<QuarterHistoryDto> last4) {
        return GameStateResponse.builder()
                .cash(s.getCash())
                .engineers(s.getEngineers())
                .salesStaff(s.getSalesStaff())
                .quality(s.getQuality())
                .simYear(s.getSimYear())
                .quarter(s.getQuarter())
                .gameOver(s.isGameOver())
                .win(s.isWin())
                .cumulativeProfit(s.getCumulativeProfit())
                .lastRevenue(s.getLastRevenue())
                .lastNetIncome(s.getLastNetIncome())
                .lastUnits(s.getLastUnits())
                .last4(last4)
                .build();
    }
}