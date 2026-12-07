package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "idClient", source = "client.idClient")
    @Mapping(target = "nomClient", source = "client.nom")
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    @Mapping(target = "immatriculationVehicule", source = "vehicule.immatriculation")
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    ReservationDTO toDto(Reservation entity);

    List<ReservationDTO> toDtoList(List<Reservation> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation toEntity(ReservationDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(ReservationDTO dto, @MappingTarget Reservation entity);
}
