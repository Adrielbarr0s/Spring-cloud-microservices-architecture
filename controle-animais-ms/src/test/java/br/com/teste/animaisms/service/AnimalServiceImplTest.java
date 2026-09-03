package br.com.teste.animaisms.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.modelmapper.ModelMapper;

import br.com.teste.animaisms.compartilhado.AnimalDto;
import br.com.teste.animaisms.model.Animal;
import br.com.teste.animaisms.repository.AnimalRepositorio;

class AnimalServiceImplTest {

    @Mock
    private AnimalRepositorio repo;

    @Spy
    private ModelMapper mapper = new ModelMapper();

    @InjectMocks
    private AnimalServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void criarAnimalDeveSalvarEConverterParaDto() {
        Animal animalSalvo = new Animal();
        animalSalvo.setId(10);
        animalSalvo.setNome("Rex");
        animalSalvo.setDono(1);
        animalSalvo.setVivo(true);

        AnimalDto entrada = new AnimalDto();
        entrada.setNome("Rex");
        entrada.setDono(1);
        entrada.setVivo(true);

        when(repo.save(any(Animal.class))).thenReturn(animalSalvo);

        AnimalDto resultado = service.criarAnimal(entrada);

        assertNotNull(resultado);
        assertEquals(10, resultado.getId());
        assertEquals("Rex", resultado.getNome());
        assertTrue(resultado.getVivo());
        verify(repo).save(any(Animal.class));
    }

    @Test
    void obterTodosDeveConverterListaDeEntidadesParaDtos() {
        Animal animal = new Animal();
        animal.setId(1);
        animal.setNome("Totó");
        animal.setDono(2);
        animal.setVivo(true);

        when(repo.findAll()).thenReturn(List.of(animal));

        List<AnimalDto> resultado = service.obterTodos();

        assertEquals(1, resultado.size());
        assertEquals("Totó", resultado.get(0).getNome());
        assertEquals(2, resultado.get(0).getDono());
    }

    @Test
    void obterPorIdQuandoExisteDeveRetornarOptionalComDto() {
        Animal animal = new Animal();
        animal.setId(3);
        animal.setNome("Luna");
        animal.setDono(4);
        animal.setVivo(false);

        when(repo.findById(3)).thenReturn(Optional.of(animal));

        Optional<AnimalDto> resultado = service.obterPorId(3);

        assertTrue(resultado.isPresent());
        assertEquals("Luna", resultado.get().getNome());
        assertFalse(resultado.get().getVivo());
    }

    @Test
    void obterPorIdQuandoNaoExisteDeveRetornarOptionalVazio() {
        when(repo.findById(99)).thenReturn(Optional.empty());

        Optional<AnimalDto> resultado = service.obterPorId(99);

        assertTrue(resultado.isEmpty());
    }

    @Test
    void obterPorDonoDeveRetornarDtosDoDono() {
        Animal animal = new Animal();
        animal.setId(5);
        animal.setNome("Cacau");
        animal.setDono(7);
        animal.setVivo(true);

        when(repo.findByDono(7)).thenReturn(List.of(animal));

        List<AnimalDto> resultado = service.obterPorDono(7);

        assertEquals(1, resultado.size());
        assertEquals("Cacau", resultado.get(0).getNome());
    }

    @Test
    void removerAnimalDeveDelegarParaRepositorio() {
        service.removerAnimal(8);

        verify(repo).deleteById(8);
    }

    @Test
    void definirComoMortoQuandoExisteDeveAtualizarESalvar() {
        Animal animal = new Animal();
        animal.setId(9);
        animal.setNome("Nina");
        animal.setDono(1);
        animal.setVivo(true);

        when(repo.findById(9)).thenReturn(Optional.of(animal));
        when(repo.save(any(Animal.class))).thenReturn(animal);

        boolean resultado = service.definirComoMorto(9);

        assertTrue(resultado);
        assertFalse(animal.getVivo());
        verify(repo).save(animal);
    }

    @Test
    void definirComoMortoQuandoNaoExisteDeveRetornarFalse() {
        when(repo.findById(10)).thenReturn(Optional.empty());

        boolean resultado = service.definirComoMorto(10);

        assertFalse(resultado);
        verify(repo, never()).save(any(Animal.class));
    }

    @Test
    void atualizarAnimalDeveDefinirIdESalvar() {
        AnimalDto entrada = new AnimalDto();
        entrada.setNome("Bidu");
        entrada.setDono(3);
        entrada.setVivo(true);

        Animal animalSalvo = new Animal();
        animalSalvo.setId(11);
        animalSalvo.setNome("Bidu");
        animalSalvo.setDono(3);
        animalSalvo.setVivo(true);

        when(repo.save(any(Animal.class))).thenReturn(animalSalvo);

        AnimalDto resultado = service.atualizarAnimal(11, entrada);

        assertEquals(11, resultado.getId());
        assertEquals("Bidu", resultado.getNome());
        verify(repo).save(any(Animal.class));
    }
}
