package com.convergent.business.simulator.repo;

import com.convergent.business.simulator.game.model.QuarterHistory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuarterHistoryRepository extends JpaRepository<QuarterHistory, Long> {
    List<QuarterHistory> findByUserIdOrderBySimYearDescQuarterDesc(Long userId, Pageable pageable);
}