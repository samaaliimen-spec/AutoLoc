package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.ReservationService;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@Tag(name = "Agences", description = "Gestion des agences")

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    @Operation(summary = "Lister les agences ", description = "Retourne tous les agences")

    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.retrieveAll();
    }
    @Operation(summary = "retourner une  agence ", description = "Retourne une agence par id ")

    @GetMapping("/{id}")
    public Reservation getOne(@PathVariable Long id) {
        return reservationService.retrieve(id);
    }
    @Operation(summary = "ajouter agences ", description = "ajoute une  agences")

    @PostMapping
    public Reservation create(@RequestBody Reservation r) {
        return reservationService.add(r);
    }
    @Operation(summary = "modifier agences ", description = "modifie  une agences")

    @PutMapping
    public Reservation update(@RequestBody Reservation r) {
        return reservationService.modify(r);
    }

    @Operation(summary = "supprimer agences ", description = "supprime une  agences")

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.remove(id);
    }
    @GetMapping("/par-client/{idClient}")
    public List<ReservationDTO> reservationsParClient(@PathVariable Long idClient) {
        return reservationService.toDTOs(reservationService.reservationsParClient(idClient));
    }
}