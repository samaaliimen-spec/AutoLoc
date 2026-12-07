package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgenceMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "nomAgence", source = "nom")
    AgenceDTO toDto(Agence entity);

    List<AgenceDTO> toDtoList(List<Agence> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "nom", source = "nomAgence")
    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Agence toEntity(AgenceDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(AgenceDTO dto, @MappingTarget Agence entity);
}
