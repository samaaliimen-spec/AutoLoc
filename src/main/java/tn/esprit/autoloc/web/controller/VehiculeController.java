package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final VehiculeService vehiculeService;

    // ===== CRUD =====
    @Operation(summary = "Lister (DTO)")
    @GetMapping
    public List<VehiculeDTO> getAll() {
        return vehiculeService.getVehicules();
    }

    @Operation(summary = "Retrouver par id (DTO)")
    @GetMapping("/{id}")
    public VehiculeDTO getOne(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @Operation(summary = "Créer (DTO validé)")
    @PostMapping
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeService.addVehicule(dto);
    }

    @Operation(summary = "Modifier (DTO validé, id obligatoire)")
    @PutMapping
    public VehiculeDTO update(@Valid @RequestBody VehiculeDTO dto) {
        return vehiculeService.modifyVehicule(dto);
    }

    @Operation(summary = "Supprimer")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.remove(id);
    }

    // ===== Recherches (atelier Keywords) =====
    @GetMapping("/search/marque")
    public List<VehiculeDTO> parMarque(@RequestParam String marque) {
        return vehiculeService.toDTOs(vehiculeService.parMarque(marque));
    }

    @GetMapping("/search/categorie")
    public List<VehiculeDTO> parCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.toDTOs(vehiculeService.parCategorie(categorie));
    }

    @GetMapping("/search/disponibles")
    public List<VehiculeDTO> disponibles() {
        return vehiculeService.toDTOs(vehiculeService.disponibles());
    }

    @GetMapping("/search/marque-contient")
    public List<VehiculeDTO> marqueContient(@RequestParam String texte) {
        return vehiculeService.toDTOs(vehiculeService.marqueContient(texte));
    }

    @GetMapping("/search/modele-commence-par")
    public List<VehiculeDTO> modeleCommencePar(@RequestParam String prefixe) {
        return vehiculeService.toDTOs(vehiculeService.modeleCommencePar(prefixe));
    }

    @GetMapping("/search/prix-superieur")
    public List<VehiculeDTO> prixSuperieur(@RequestParam(defaultValue = "100") BigDecimal seuil) {
        return vehiculeService.toDTOs(vehiculeService.tarifSuperieurA(seuil));
    }

    @GetMapping("/search/prix-inferieur")
    public List<VehiculeDTO> prixInferieur(@RequestParam(defaultValue = "50") BigDecimal seuil) {
        return vehiculeService.toDTOs(vehiculeService.tarifInferieurA(seuil));
    }

    @GetMapping("/search/prix-minimum")
    public List<VehiculeDTO> prixMinimum(@RequestParam(defaultValue = "80") BigDecimal seuil) {
        return vehiculeService.toDTOs(vehiculeService.tarifSuperieurOuEgalA(seuil));
    }

    @GetMapping("/search/marque-disponible")
    public List<VehiculeDTO> marqueDisponible(@RequestParam String marque) {
        return vehiculeService.toDTOs(vehiculeService.parMarqueEtStatut(marque, StatutVehicule.DISPONIBLE));
    }

    @GetMapping("/search/categories")
    public List<VehiculeDTO> deuxCategories(
            @RequestParam(defaultValue = "SUV") CategorieVehicule categorie1,
            @RequestParam(defaultValue = "BERLINE") CategorieVehicule categorie2) {
        return vehiculeService.toDTOs(vehiculeService.parCategorieOu(categorie1, categorie2));
    }

    @GetMapping("/search/marque-economique")
    public List<VehiculeDTO> marqueEconomique(@RequestParam String marque,
                                              @RequestParam(defaultValue = "100") BigDecimal seuil) {
        return vehiculeService.toDTOs(vehiculeService.parMarqueTarifInferieur(marque, seuil));
    }

    @GetMapping("/search/disponibles-tri-croissant")
    public List<VehiculeDTO> disponiblesCroissant() {
        return vehiculeService.toDTOs(vehiculeService.disponiblesTarifCroissant());
    }

    @GetMapping("/search/tri-decroissant")
    public List<VehiculeDTO> triDecroissant() {
        return vehiculeService.toDTOs(vehiculeService.tousTarifDecroissant());
    }

    // ===== DTO construit en JPQL (SELECT new ...) =====
    @Operation(summary = "Résumé des véhicules d'une ville (projection JPQL)")
    @GetMapping("/resume")
    public List<VehiculeResumeDTO> resumeParVille(@RequestParam String ville) {
        return vehiculeService.resumesParVille(ville);
    }

    // ===== Affectations =====
    @PutMapping("/{id}/agence/{idAgence}")
    public VehiculeDTO affecterVehicule(@PathVariable Long id, @PathVariable Long idAgence) {
        return vehiculeService.toDTO(vehiculeService.affecterVehicule(id, idAgence));
    }

    @PutMapping("/{id}/equipements/{idEquipement}")
    public VehiculeDTO affecterEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeService.toDTO(vehiculeService.affecterEquipement(id, idEquipement));
    }

    @DeleteMapping("/{id}/equipements/{idEquipement}")
    public VehiculeDTO desaffecterEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return vehiculeService.toDTO(vehiculeService.desaffecterEquipement(id, idEquipement));
    }
    @GetMapping("/par-agence/{idAgence}")
    public List<VehiculeDTO> vehiculesParAgence(@PathVariable Long idAgence) {
        return vehiculeService.toDTOs(vehiculeService.vehiculesParAgence(idAgence));
    }
}