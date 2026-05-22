package fr.eni.avis.repository;

import fr.eni.avis.bo.Bouteille;
import fr.eni.avis.bo.BouteilleId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BouteilleRepository extends MongoRepository<Bouteille, BouteilleId> {
}