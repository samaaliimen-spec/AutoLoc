package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.service.tarification.TarificationService;

@Tag(name = "Tarification", description = "Calcul du prix d'une location (patron Strategy)")
@RestController
@RequestMapping("/vehicules/{id}/tarif")
@RequiredArgsConstructor
public class TarificationController {

    private final VehiculeService vehiculeService;
    private final TarificationService tarificationService;

    @Operation(summary = "Calculer le prix : type = standard | weekend | longueDuree | entreprise")
    @GetMapping
    public double calculer(@PathVariable Long id,
                           @RequestParam(defaultValue = "standard") String type,
                           @RequestParam int jours) {
        return tarificationService.calculerTarif(vehiculeService.retrieve(id), jours, type);
    }
}
