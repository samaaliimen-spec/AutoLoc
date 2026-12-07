package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MaintenanceService implements ICrudService<Maintenance, Long> {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;

    // ===== CRUD (entités) =====

    @Override
    public List<Maintenance> retrieveAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    public Maintenance retrieve(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable : " + id));
    }

    @Override
    public Maintenance add(Maintenance e) {
        return maintenanceRepository.save(e);
    }

    @Override
    public Maintenance modify(Maintenance e) {
        return maintenanceRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        maintenanceRepository.deleteById(id);
    }

    // ===== Méthodes DTO : conversion MANUELLE (sans MapStruct), comme dans le cours =====

    public MaintenanceDTO getMaintenance(Long id) {
        return convertToDto(retrieve(id));
    }

    public List<MaintenanceDTO> getMaintenances() {
        return toDTOs(retrieveAll());
    }

    public MaintenanceDTO toDTO(Maintenance m) {
        return convertToDto(m);
    }

    public List<MaintenanceDTO> toDTOs(List<Maintenance> list) {
        return list.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public MaintenanceDTO addMaintenance(MaintenanceDTO dto) {
        return convertToDto(add(convertToEntity(dto, new Maintenance())));
    }

    public MaintenanceDTO modifyMaintenance(MaintenanceDTO dto) {
        if (dto.getIdMaintenance() == null) {
            throw new IllegalArgumentException("idMaintenance est obligatoire pour la modification");
        }
        return convertToDto(modify(convertToEntity(dto, retrieve(dto.getIdMaintenance()))));
    }

    // Entité -> DTO
    private MaintenanceDTO convertToDto(Maintenance m) {
        MaintenanceDTO dto = new MaintenanceDTO();
        dto.setIdMaintenance(m.getIdMaintenance());
        dto.setDateDebut(m.getDateDebut());
        dto.setDateFin(m.getDateFin());
        dto.setDescription(m.getDescription());
        if (m.getVehicule() != null) {
            dto.setIdVehicule(m.getVehicule().getIdVehicule());
            dto.setImmatriculationVehicule(m.getVehicule().getImmatriculation());
        }
        return dto;
    }

    // DTO -> Entité
    private Maintenance convertToEntity(MaintenanceDTO dto, Maintenance m) {
        m.setDateDebut(dto.getDateDebut());
        m.setDateFin(dto.getDateFin());
        m.setDescription(dto.getDescription());
        m.setVehicule(vehiculeRepository.findById(dto.getIdVehicule())
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable : " + dto.getIdVehicule())));
        return m;
    }

    // ===== Recherches (atelier Keywords) =====

    public List<Maintenance> finEntre(LocalDate debut, LocalDate fin) {
        return maintenanceRepository.findByDateFinBetween(debut, fin);
    }
}
