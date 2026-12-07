package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "nomAgence", source = "agence.nom")
    EmployeDTO toDto(Employe entity);

    List<EmployeDTO> toDtoList(List<Employe> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(EmployeDTO dto, @MappingTarget Employe entity);
}
