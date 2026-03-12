package com.example.jogo.api;

import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class GameService {

    public GameResponse analyzeGame(JogoResponse jogoResponse) {

        JogoResponse.Results jogo = jogoResponse.results().get(0);

        String response = shouldPlayGame(jogo);

        return new GameResponse(response);
    }

    private String shouldPlayGame(JogoResponse.Results jogo) {

        int anoAtual = LocalDate.now().getYear();
        int anoLancamento = LocalDate.parse(jogo.released()).getYear();

        boolean recente = (anoAtual - anoLancamento) <= 10;

        if (jogo.rating() >= 4.5 && jogo.ratingsCount() > 1000 && recente) {
            return "⭐⭐⭐ Altamente recomendado! Jogo muito bem avaliado, popular e relativamente recente.";
        }

        if (jogo.rating() >= 3.5 && jogo.rating() < 4.5) {
            return "⭐⭐ Vale a pena jogar. O jogo tem avaliações razoáveis.";
        }

        return "⭐ Melhor ver um filme. O jogo tem avaliações baixas ou pouca popularidade.";
    }

}