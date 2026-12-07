package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement entity);

    List<PaiementDTO> toDtoList(List<Paiement> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(PaiementDTO dto, @MappingTarget Paiement entity);
}
