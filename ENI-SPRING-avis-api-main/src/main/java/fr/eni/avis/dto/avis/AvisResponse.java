package fr.eni.avis.dto.avis;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AvisResponse {

    private String id;

    private int note;

    private String commentaire;

    private LocalDateTime date;

    private String pseudo;

    private int quantiteCommandee;

    private String nomBouteille;
}