package com.meuexemplo.controle_de_pessoas;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;

import com.meuexemplo.controle_de_pessoas.client.AnimaisFeignClient;
import com.meuexemplo.controle_de_pessoas.repository.PessoaRepository;
import com.meuexemplo.controle_de_pessoas.repository.UsuarioRepository;

@SpringBootTest
@TestPropertySource(properties = {
		"spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration",
		"spring.cloud.discovery.enabled=false"
})
class ControleDePessoasApplicationTests {

	@MockBean
	private UsuarioRepository usuarioRepository;

	@MockBean
	private PessoaRepository pessoaRepository;

	@MockBean
	private AnimaisFeignClient animaisFeignClient;

	@Test
	void contextLoads() {
	}

}
