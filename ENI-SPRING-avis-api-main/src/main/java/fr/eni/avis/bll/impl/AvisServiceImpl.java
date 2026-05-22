package fr.eni.avis.bll.impl;

import fr.eni.avis.bll.AvisService;
import fr.eni.avis.bo.Avis;
import fr.eni.avis.bo.Bouteille;
import fr.eni.avis.bo.BouteilleId;
import fr.eni.avis.bo.Client;
import fr.eni.avis.dto.avis.AvisResponse;
import fr.eni.avis.dto.avis.CreateAvisRequest;
import fr.eni.avis.dto.avis.UpdateAvisRequest;
import fr.eni.avis.repository.AvisRepository;
import fr.eni.avis.repository.BouteilleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvisServiceImpl implements AvisService {

    private final AvisRepository avisRepository;

    private final BouteilleRepository bouteilleRepository;

    @Override
    public AvisResponse create(CreateAvisRequest request) {

        BouteilleId bouteilleId = new BouteilleId(
                request.getIdBouteille(),
                request.getIdRegion(),
                request.getIdCouleur()
        );

        Bouteille bouteille = bouteilleRepository.findById(bouteilleId)
                .orElseThrow(() -> new RuntimeException("Bouteille introuvable"));

        Client client = new Client(
                request.getPseudo(),
                request.getQuantiteCommandee()
        );

        Avis avis = new Avis();

        avis.setNote(request.getNote());
        avis.setCommentaire(request.getCommentaire());
        avis.setDate(LocalDateTime.now());
        avis.setClient(client);
        avis.setBouteille(bouteille);

        Avis saved = avisRepository.save(avis);

        return mapToResponse(saved);
    }

    @Override
    public AvisResponse getById(String id) {

        Avis avis = avisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avis introuvable"));

        return mapToResponse(avis);
    }

    @Override
    public List<AvisResponse> getAll() {

        return avisRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AvisResponse update(String id, UpdateAvisRequest request) {

        Avis avis = avisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avis introuvable"));

        avis.setNote(request.getNote());
        avis.setCommentaire(request.getCommentaire());

        Avis updated = avisRepository.save(avis);

        return mapToResponse(updated);
    }

    @Override
    public void delete(String id) {

        if (!avisRepository.existsById(id)) {
            throw new RuntimeException("Avis introuvable");
        }

        avisRepository.deleteById(id);
    }

    private AvisResponse mapToResponse(Avis avis) {

        return AvisResponse.builder()
                .id(avis.getId())
                .note(avis.getNote())
                .commentaire(avis.getCommentaire())
                .date(avis.getDate())
                .pseudo(avis.getClient().getPseudo())
                .quantiteCommandee(avis.getClient().getQuantiteCommandee())
                .nomBouteille(avis.getBouteille().getNom())
                .build();
    }
}