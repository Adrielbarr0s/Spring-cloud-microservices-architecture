package com.meuexemplo.controle_de_pessoas.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.meuexemplo.controle_de_pessoas.dto.AnimalResponseDTO;

@FeignClient(name = "controle-animais-ms")
public interface AnimaisFeignClient {

    @GetMapping("/api/animais/{dono}/lista")
    List<AnimalResponseDTO> obterAnimaisPorDono(@PathVariable("dono") Integer dono);
}
