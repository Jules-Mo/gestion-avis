package fr.eni.avis.dto.avis;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAvisRequest {

    @Min(0)
    @Max(5)
    private int note;

    @NotBlank
    private String commentaire;

    @NotBlank
    private String pseudo;

    @Min(1)
    private int quantiteCommandee;

    @NotNull
    private Integer idBouteille;

    @NotNull
    private Integer idRegion;

    @NotNull
    private Integer idCouleur;
}