package br.com.teste.animaisms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import br.com.teste.animaisms.compartilhado.AnimalDto;
import br.com.teste.animaisms.model.Animal;
import br.com.teste.animaisms.repository.AnimalRepositorio;

@ExtendWith(MockitoExtension.class)
class AnimalServiceTest {

    @Mock
    private AnimalRepositorio repo;

    @InjectMocks
    private AnimalServiceImpl service;

    private Animal animal;
    private AnimalDto animalDto;

    @BeforeEach
    void setUp() {
        animal = new Animal();
        animal.setId(1);
        animal.setNome("Rex");
        animal.setDono(1);

        animalDto = new ModelMapper().map(animal, AnimalDto.class);
    }

    @Test
    void testObterTodos() {
        List<Animal> lista = new ArrayList<>();
        lista.add(animal);

        when(repo.findAll()).thenReturn(lista);

        List<AnimalDto> resultado = service.obterTodos();

        assertEquals(1, resultado.size());
        assertEquals("Rex", resultado.get(0).getNome());
    }

    @Test
    void testCriarAnimal() {
        when(repo.save(any(Animal.class))).thenReturn(animal);

        AnimalDto salva = service.criarAnimal(animalDto);

        assertEquals("Rex", salva.getNome());
        assertEquals(1, salva.getId());
    }

    @Test
    void testObterPorId() {
        when(repo.findById(1)).thenReturn(Optional.of(animal));

        Optional<AnimalDto> resultado = service.obterPorId(1);

        assertTrue(resultado.isPresent());
        assertEquals("Rex", resultado.get().getNome());
    }
}
