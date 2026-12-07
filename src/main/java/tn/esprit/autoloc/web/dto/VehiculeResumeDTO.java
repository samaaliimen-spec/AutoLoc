package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/** DTO construit directement par la requête JPQL (SELECT new ...). L'ordre des champs = ordre du constructeur. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehiculeResumeDTO {
    private String immatriculation;
    private String marque;
    private String modele;
    private BigDecimal tarifJournalier;
    private String nomAgence;
}
