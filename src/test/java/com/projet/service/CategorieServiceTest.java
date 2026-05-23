package com.projet.service;

import com.projet.model.Categorie;
import com.projet.repository.CategorieRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategorieServiceTest {

    @Mock
    private CategorieRepository repository;

    @InjectMocks
    private CategorieService service;

    private Categorie categorie;

    @BeforeEach
    void setUp() {
        categorie = new Categorie();
        categorie.setId(1L);
        categorie.setNom("Coques");
        categorie.setDescription("Coques de protection");
    }

    @Test
    void findAll_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(categorie));
        List<Categorie> result = service.findAll();
        assertEquals(1, result.size());
        assertEquals("Coques", result.get(0).getNom());
        verify(repository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnCategorie() {
        when(repository.findById(1L)).thenReturn(Optional.of(categorie));
        Categorie result = service.findById(1L);
        assertNotNull(result);
        assertEquals("Coques", result.getNom());
    }

    @Test
    void findById_shouldThrowException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.findById(99L));
    }

    @Test
    void save_shouldReturnSavedCategorie() {
        when(repository.save(categorie)).thenReturn(categorie);
        Categorie result = service.save(categorie);
        assertNotNull(result);
        assertEquals("Coques", result.getNom());
        verify(repository, times(1)).save(categorie);
    }

    @Test
    void update_shouldUpdateAndReturn() {
        Categorie updated = new Categorie();
        updated.setNom("Coques Pro");
        updated.setDescription("Nouvelle description");

        when(repository.findById(1L)).thenReturn(Optional.of(categorie));
        when(repository.save(any(Categorie.class))).thenReturn(categorie);

        Categorie result = service.update(1L, updated);
        assertNotNull(result);
        verify(repository, times(1)).save(any(Categorie.class));
    }

    @Test
    void delete_shouldCallRepository() {
        doNothing().when(repository).deleteById(1L);
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}