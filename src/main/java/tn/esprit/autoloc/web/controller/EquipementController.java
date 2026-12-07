package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.service.EquipementService;
import tn.esprit.autoloc.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Equipements")
@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final EquipementService equipementService;

    @Operation(summary = "Lister (DTO)")
    @GetMapping
    public List<EquipementDTO> getAll() {
        return equipementService.getEquipements();
    }

    @Operation(summary = "Retrouver par id (DTO)")
    @GetMapping("/{id}")
    public EquipementDTO getOne(@PathVariable Long id) {
        return equipementService.getEquipement(id);
    }

    @Operation(summary = "Créer (DTO validé)")
    @PostMapping
    public EquipementDTO create(@Valid @RequestBody EquipementDTO dto) {
        return equipementService.addEquipement(dto);
    }

    @Operation(summary = "Modifier (DTO validé, id obligatoire)")
    @PutMapping
    public EquipementDTO update(@Valid @RequestBody EquipementDTO dto) {
        return equipementService.modifyEquipement(dto);
    }

    @Operation(summary = "Supprimer")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        equipementService.remove(id);
    }
}
