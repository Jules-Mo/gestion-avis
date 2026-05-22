package fr.eni.avis.repository;

import fr.eni.avis.bo.Avis;
import fr.eni.avis.bo.Bouteille;
import fr.eni.avis.bo.BouteilleId;
import fr.eni.avis.bo.Client;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
public class TestAvisRepository {

    @Autowired
    private AvisRepository avisRepository;

    @Autowired
    private BouteilleRepository bouteilleRepository;

    private Avis avis;

    @BeforeEach
    void setUp() {

        avisRepository.deleteAll();
        bouteilleRepository.deleteAll();

        Bouteille bouteille = new Bouteille(
                new BouteilleId(1, 2, 3),
                "Bordeaux Rouge"
        );

        bouteilleRepository.save(bouteille);

        Client client = new Client(
                "john",
                5
        );

        avis = new Avis();

        avis.setNote(5);
        avis.setCommentaire("Excellent vin");
        avis.setDate(LocalDateTime.now());
        avis.setClient(client);
        avis.setBouteille(bouteille);
    }

    @Test
    @DisplayName("CREATE - Sauvegarder un avis")
    void shouldSaveAvis() {

        Avis saved = avisRepository.save(avis);

        assertNotNull(saved.getId());

        assertEquals(5, saved.getNote());

        assertEquals(
                "Excellent vin",
                saved.getCommentaire()
        );
    }

    @Test
    @DisplayName("READ - Trouver un avis par id")
    void shouldFindAvisById() {

        Avis saved = avisRepository.save(avis);

        Optional<Avis> found =
                avisRepository.findById(saved.getId());

        assertTrue(found.isPresent());

        assertEquals(
                saved.getId(),
                found.get().getId()
        );
    }

    @Test
    @DisplayName("READ - Trouver tous les avis")
    void shouldFindAllAvis() {

        avisRepository.save(avis);

        Avis second = new Avis();

        second.setNote(3);
        second.setCommentaire("Correct");
        second.setDate(LocalDateTime.now());
        second.setClient(new Client("alice", 2));
        second.setBouteille(avis.getBouteille());

        avisRepository.save(second);

        List<Avis> avisList = avisRepository.findAll();

        assertEquals(2, avisList.size());
    }

    @Test
    @DisplayName("UPDATE - Modifier un avis")
    void shouldUpdateAvis() {

        Avis saved = avisRepository.save(avis);

        saved.setCommentaire("Vin exceptionnel");

        saved.setNote(4);

        Avis updated = avisRepository.save(saved);

        assertEquals(
                "Vin exceptionnel",
                updated.getCommentaire()
        );

        assertEquals(4, updated.getNote());
    }

    @Test
    @DisplayName("DELETE - Supprimer un avis")
    void shouldDeleteAvis() {

        Avis saved = avisRepository.save(avis);

        avisRepository.deleteById(saved.getId());

        Optional<Avis> deleted =
                avisRepository.findById(saved.getId());

        assertFalse(deleted.isPresent());
    }

}
