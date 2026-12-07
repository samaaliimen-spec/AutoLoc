package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceDTO {

    private Long idMaintenance;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @NotNull(message = "La date de début est obligatoire")
    private LocalDate dateDebut;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
    private String description;

    @NotNull(message = "Le véhicule est obligatoire")
    private Long idVehicule;

    // lecture seule
    private String immatriculationVehicule;

    @JsonIgnore
    @AssertTrue(message = "La date de fin doit être postérieure ou égale à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
