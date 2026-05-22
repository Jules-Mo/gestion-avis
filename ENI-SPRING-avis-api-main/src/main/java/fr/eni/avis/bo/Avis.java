package fr.eni.avis.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "avis")
public class Avis {

    @Id
    private String id;

    @Field(name = "note")
    private int note;

    @Field(name = "comment")
    private String commentaire;

    @Field(name = "date")
    private LocalDateTime date;

    @Field(name = "client")
    private Client client;

    @DBRef
    private Bouteille bouteille;
}