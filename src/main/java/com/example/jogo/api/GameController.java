package com.example.jogo.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/games")
public class GameController {

    private final RawgClient rawgClient;
    private final GameService gameService;

    public GameController(RawgClient rawgClient, GameService gameService) {
        this.rawgClient = rawgClient;
        this.gameService = gameService;
    }

    @GetMapping
    public GameResponse getRecommendation(@RequestParam String nome) {

        JogoResponse response = rawgClient.getJogo(
                "506e31df316e4a8ca8827875caed0a5d",
                nome
        );

        return gameService.analyzeGame(response);
    }
}