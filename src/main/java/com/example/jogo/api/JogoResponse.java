package com.example.jogo.api;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record JogoResponse (
        @JsonProperty("results")
        List<Results> results

){
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Results(
            String name,
            Double rating,
            String background_image,
            @JsonProperty("ratings_count")
            Double ratingsCount,
            String released
    ){}
}


