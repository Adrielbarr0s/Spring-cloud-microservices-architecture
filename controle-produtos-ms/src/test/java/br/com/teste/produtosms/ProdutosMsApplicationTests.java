package br.com.teste.produtosms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;

import br.com.teste.produtosms.repository.CategoriaRepository;
import br.com.teste.produtosms.repository.ProdutoRepository;

@SpringBootTest(classes = ProdutosMsApplication.class)
@TestPropertySource(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration",
        "spring.cloud.discovery.enabled=false"
})
class ProdutosMsApplicationTests {

    @MockBean
    private ProdutoRepository produtoRepository;

    @MockBean
    private CategoriaRepository categoriaRepository;

    @Test
    void contextLoads() {
    }

}
