package com.projet.service;

import com.projet.model.*;
import com.projet.repository.AccessoireRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccessoireServiceTest {

    @Mock
    private AccessoireRepository repository;

    @InjectMocks
    private AccessoireService service;

    private Accessoire accessoire;

    @BeforeEach
    void setUp() {
        Marque marque = new Marque();
        marque.setId(1L);
        marque.setNom("Samsung");

        Categorie categorie = new Categorie();
        categorie.setId(1L);
        categorie.setNom("Coques");

        accessoire = new Accessoire();
        accessoire.setId(1L);
        accessoire.setNom("Coque Samsung S24");
        accessoire.setPrix(new BigDecimal("19.99"));
        accessoire.setStock(50);
        accessoire.setType("Coque");
        accessoire.setMarque(marque);
        accessoire.setCategorie(categorie);
    }

    @Test
    void findAll_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(accessoire));
        List<Accessoire> result = service.findAll();
        assertEquals(1, result.size());
        assertEquals("Coque Samsung S24", result.get(0).getNom());
        verify(repository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnAccessoire() {
        when(repository.findById(1L)).thenReturn(Optional.of(accessoire));
        Accessoire result = service.findById(1L);
        assertNotNull(result);
        assertEquals("Coque Samsung S24", result.getNom());
        assertEquals(new BigDecimal("19.99"), result.getPrix());
    }

    @Test
    void findById_shouldThrowException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.findById(99L));
    }

    @Test
    void save_shouldReturnSavedAccessoire() {
        when(repository.save(accessoire)).thenReturn(accessoire);
        Accessoire result = service.save(accessoire);
        assertNotNull(result);
        assertEquals("Coque Samsung S24", result.getNom());
        verify(repository, times(1)).save(accessoire);
    }

    @Test
    void update_shouldUpdateAndReturn() {
        Accessoire updated = new Accessoire();
        updated.setNom("Coque Samsung S24 Ultra");
        updated.setPrix(new BigDecimal("24.99"));
        updated.setStock(30);
        updated.setType("Coque");
        updated.setMarque(accessoire.getMarque());
        updated.setCategorie(accessoire.getCategorie());

        when(repository.findById(1L)).thenReturn(Optional.of(accessoire));
        when(repository.save(any(Accessoire.class))).thenReturn(accessoire);

        Accessoire result = service.update(1L, updated);
        assertNotNull(result);
        verify(repository, times(1)).save(any(Accessoire.class));
    }

    @Test
    void delete_shouldCallRepository() {
        doNothing().when(repository).deleteById(1L);
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void save_shouldSetCorrectPrice() {
        accessoire.setPrix(new BigDecimal("9.99"));
        when(repository.save(accessoire)).thenReturn(accessoire);
        Accessoire result = service.save(accessoire);
        assertEquals(new BigDecimal("9.99"), result.getPrix());
    }

    @Test
    void findAll_shouldReturnEmpty_whenNoData() {
        when(repository.findAll()).thenReturn(List.of());
        List<Accessoire> result = service.findAll();
        assertTrue(result.isEmpty());
    }
}