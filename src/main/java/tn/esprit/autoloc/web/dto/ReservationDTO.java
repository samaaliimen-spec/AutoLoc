package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.StatutReservation;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDTO {

    private Long idReservation;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @NotNull(message = "Le statut est obligatoire")
    private StatutReservation statut;

    @NotNull(message = "Le client est obligatoire")
    private Long idClient;

    // lecture seule
    private String nomClient;

    @NotNull(message = "Le véhicule est obligatoire")
    private Long idVehicule;

    // lecture seule
    private String immatriculationVehicule;

    // optionnel : contrat existant à associer
    private Long idContrat;

    @JsonIgnore
    @AssertTrue(message = "La date de fin doit être postérieure ou égale à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
