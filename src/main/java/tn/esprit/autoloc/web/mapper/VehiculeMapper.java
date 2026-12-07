package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDTO toDto(Vehicule entity);

    List<VehiculeDTO> toDtoList(List<Vehicule> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(VehiculeDTO dto, @MappingTarget Vehicule entity);

    // Equipement -> String : remplit List<String> equipements
    default String libelle(Equipement equipement) {
        return equipement == null ? null : equipement.getLibelle();
    }
}
