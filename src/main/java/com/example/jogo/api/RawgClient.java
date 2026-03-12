package com.example.jogo.api;


import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.bind.annotation.RequestParam;

@HttpExchange(
        url = "https://api.rawg.io/api/games",
        accept = "application/json"
)
public interface RawgClient {

    @GetExchange
    JogoResponse getJogo(
            @RequestParam String key,
            @RequestParam String search
    );
}
