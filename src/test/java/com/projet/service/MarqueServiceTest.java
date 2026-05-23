package com.projet.service;

import com.projet.model.Marque;
import com.projet.repository.MarqueRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MarqueServiceTest {

    @Mock
    private MarqueRepository repository;

    @InjectMocks
    private MarqueService service;

    private Marque marque;

    @BeforeEach
    void setUp() {
        marque = new Marque();
        marque.setId(1L);
        marque.setNom("Samsung");
        marque.setDescription("Samsung Electronics");
        marque.setPaysOrigine("Corée du Sud");
    }

    @Test
    void findAll_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(marque));
        List<Marque> result = service.findAll();
        assertEquals(1, result.size());
        assertEquals("Samsung", result.get(0).getNom());
        verify(repository, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnMarque() {
        when(repository.findById(1L)).thenReturn(Optional.of(marque));
        Marque result = service.findById(1L);
        assertNotNull(result);
        assertEquals("Samsung", result.getNom());
    }

    @Test
    void findById_shouldThrowException_whenNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.findById(99L));
    }

    @Test
    void save_shouldReturnSavedMarque() {
        when(repository.save(marque)).thenReturn(marque);
        Marque result = service.save(marque);
        assertNotNull(result);
        assertEquals("Samsung", result.getNom());
        verify(repository, times(1)).save(marque);
    }

    @Test
    void update_shouldUpdateAndReturn() {
        Marque updated = new Marque();
        updated.setNom("Samsung Pro");
        updated.setDescription("Updated");
        updated.setPaysOrigine("Corée");

        when(repository.findById(1L)).thenReturn(Optional.of(marque));
        when(repository.save(any(Marque.class))).thenReturn(marque);

        Marque result = service.update(1L, updated);
        assertNotNull(result);
        verify(repository, times(1)).save(any(Marque.class));
    }

    @Test
    void delete_shouldCallRepository() {
        doNothing().when(repository).deleteById(1L);
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}