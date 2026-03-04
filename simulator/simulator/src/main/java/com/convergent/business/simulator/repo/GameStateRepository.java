package com.convergent.business.simulator.repo;

import com.convergent.business.simulator.game.model.GameState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GameStateRepository extends JpaRepository<GameState, Long> {
    Optional<GameState> findByUserId(Long userId);
}