package com.example.jogo.api;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(RawgClient.class)
public class HttpClientConfig {
}