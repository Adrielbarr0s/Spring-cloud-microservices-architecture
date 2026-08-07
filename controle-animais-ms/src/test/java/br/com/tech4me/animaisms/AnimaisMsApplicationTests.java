package br.com.tech4me.animaisms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;

import br.com.teste.animaisms.AnimaisMsApplication;
import br.com.teste.animaisms.repository.AnimalRepositorio;

@SpringBootTest(classes = AnimaisMsApplication.class)
@TestPropertySource(properties = {
        "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration",
        "spring.cloud.discovery.enabled=false"
})
class AnimaisMsApplicationTests {

    @MockBean
    private AnimalRepositorio animalRepositorio;

    @Test
    void contextLoads() {
    }
}
