package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.service.AgenceService;
import tn.esprit.autoloc.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Agences")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final AgenceService agenceService;

    @Operation(summary = "Lister (DTO)")
    @GetMapping
    public List<AgenceDTO> getAll() {
        return agenceService.getAgences();
    }

    @Operation(summary = "Retrouver par id (DTO)")
    @GetMapping("/{id}")
    public AgenceDTO getOne(@PathVariable Long id) {
        return agenceService.getAgence(id);
    }

    @Operation(summary = "Créer (DTO validé)")
    @PostMapping
    public AgenceDTO create(@Valid @RequestBody AgenceDTO dto) {
        return agenceService.addAgence(dto);
    }

    @Operation(summary = "Modifier (DTO validé, id obligatoire)")
    @PutMapping
    public AgenceDTO update(@Valid @RequestBody AgenceDTO dto) {
        return agenceService.modifyAgence(dto);
    }

    @Operation(summary = "Supprimer")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        agenceService.remove(id);
    }

    @GetMapping("/search/ville")
    public List<AgenceDTO> parVille(@RequestParam String ville) {
        return agenceService.toDTOs(agenceService.parVille(ville));
    }
    @GetMapping("/search/nom-se-termine-par")
    public List<AgenceDTO> nomSeTerminePar(@RequestParam String suffixe) {
        return agenceService.toDTOs(agenceService.nomSeTerminePar(suffixe));
    }
    @GetMapping("/stats/vehicules")
    public List<StatAgenceDTO> nbVehiculesParAgence() {
        return agenceService.nbVehiculesParAgence();
    }
}
