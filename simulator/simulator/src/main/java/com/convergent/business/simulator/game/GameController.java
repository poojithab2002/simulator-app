package com.convergent.business.simulator.game;

import com.convergent.business.simulator.game.dto.AdvanceRequest;
import com.convergent.business.simulator.game.dto.GameStateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/game")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @GetMapping("/state")
    public GameStateResponse state(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return gameService.getOrCreateState(userId);
    }

    @PostMapping("/advance")
    public GameStateResponse advance(@RequestBody AdvanceRequest req, Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return gameService.advance(userId, req);
    }
}