package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Esprit");
        entreprise.setAdresse("Tunis");
    }

    @Test
    void testAddEntreprise() {
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);
        Entreprise result = entrepriseService.addEntreprise(entreprise);
        assertNotNull(result);
        assertEquals("Esprit", result.getNom());
        verify(entrepriseRepository, times(1)).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        entreprise.setAdresse("Ariana");
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);
        Entreprise result = entrepriseService.updateEntreprise(entreprise);
        assertEquals("Ariana", result.getAdresse());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetEntrepriseByIdFound() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));
        Entreprise result = entrepriseService.getEntrepriseById(1L);
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void testGetAllEntreprises() {
        Entreprise e2 = new Entreprise();
        e2.setId(2L);
        e2.setNom("Vermeg");
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise, e2));
        List<Entreprise> result = entrepriseService.getAllEntreprises();
        assertEquals(2, result.size());
        verify(entrepriseRepository).findAll();
    }
}
