package com.meuexemplo.controle_de_pessoas.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "controle-animais-ms") // Nome com que o serviço se registou no Eureka
public interface AnimaisFeignClient {

    @GetMapping("/api/animais") // Rota de busca de animais no outro microsserviço
    List<Object> obterAnimais(); 
}
