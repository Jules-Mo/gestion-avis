package fr.eni.avis.repository;

import fr.eni.avis.bo.Bouteille;
import fr.eni.avis.bo.BouteilleId;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class TestBouteilleRepository {

    @Autowired
    private BouteilleRepository bouteilleRepository;

    private Bouteille bouteille;

    private BouteilleId buildId() {
        return new BouteilleId(1, 2, 3);
    }

    @BeforeEach
    void setUp() {

        bouteilleRepository.deleteAll();

        bouteille = new Bouteille(
                buildId(),
                "Bordeaux Rouge"
        );
    }

    @Test
    @DisplayName("CREATE - Sauvegarder une bouteille")
    void shouldSaveBouteille() {

        Bouteille saved = bouteilleRepository.save(bouteille);

        assertNotNull(saved.getId());

        assertEquals(
                "Bordeaux Rouge",
                saved.getNom()
        );

        assertEquals(
                buildId(),
                saved.getId()
        );
    }

    @Test
    @DisplayName("READ - Trouver une bouteille par id")
    void shouldFindBouteilleById() {

        Bouteille saved = bouteilleRepository.save(bouteille);

        Optional<Bouteille> found =
                bouteilleRepository.findById(saved.getId());

        assertTrue(found.isPresent());

        assertEquals(
                saved.getId(),
                found.get().getId()
        );
    }

    @Test
    @DisplayName("READ - Trouver toutes les bouteilles")
    void shouldFindAllBouteilles() {

        bouteilleRepository.save(bouteille);

        Bouteille second = new Bouteille(
                new BouteilleId(4, 5, 6),
                "Bourgogne Blanc"
        );

        bouteilleRepository.save(second);

        List<Bouteille> list = bouteilleRepository.findAll();

        assertEquals(2, list.size());
    }

    @Test
    @DisplayName("UPDATE - Modifier une bouteille")
    void shouldUpdateBouteille() {

        Bouteille saved = bouteilleRepository.save(bouteille);

        saved.setNom("Bordeaux Grand Cru");

        Bouteille updated = bouteilleRepository.save(saved);

        assertEquals(
                "Bordeaux Grand Cru",
                updated.getNom()
        );
    }

    @Test
    @DisplayName("DELETE - Supprimer une bouteille")
    void shouldDeleteBouteille() {

        Bouteille saved = bouteilleRepository.save(bouteille);

        bouteilleRepository.deleteById(saved.getId());

        Optional<Bouteille> deleted =
                bouteilleRepository.findById(saved.getId());

        assertFalse(deleted.isPresent());
    }
}