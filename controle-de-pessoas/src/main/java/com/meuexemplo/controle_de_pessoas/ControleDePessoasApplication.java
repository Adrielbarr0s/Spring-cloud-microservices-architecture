package com.meuexemplo.controle_de_pessoas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients; // 👉 Importação do Feign

@SpringBootApplication
@EnableFeignClients // 👉 Ligando a chave do Feign!
public class ControleDePessoasApplication {

	public static void main(String[] args) {
		SpringApplication.run(ControleDePessoasApplication.class, args);
	}

}