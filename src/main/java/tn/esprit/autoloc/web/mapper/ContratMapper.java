package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "idReservation", source = "reservation.idReservation")
    ContratDTO toDto(Contrat entity);

    List<ContratDTO> toDtoList(List<Contrat> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(ContratDTO dto, @MappingTarget Contrat entity);
}
