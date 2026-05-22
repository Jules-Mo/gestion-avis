package fr.eni.avis.bll;

import fr.eni.avis.dto.avis.AvisResponse;
import fr.eni.avis.dto.avis.CreateAvisRequest;
import fr.eni.avis.dto.avis.UpdateAvisRequest;

import java.util.List;

public interface AvisService {

    AvisResponse create(CreateAvisRequest request);

    AvisResponse getById(String id);

    List<AvisResponse> getAll();

    AvisResponse update(String id, UpdateAvisRequest request);

    void delete(String id);
}
