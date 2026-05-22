package fr.eni.avis.dto.avis;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateAvisRequest {

    @Min(0)
    @Max(5)
    private int note;

    @NotBlank
    private String commentaire;
}