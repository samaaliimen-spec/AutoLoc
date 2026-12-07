package tn.esprit.autoloc.web.mapper;

import org.mapstruct.InheritConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // ===== Entité -> DTO (réponses) =====
    @Mapping(target = "numPermis", ignore = true)
    ClientDTO toDto(Client entity);

    List<ClientDTO> toDtoList(List<Client> entities);

    // ===== DTO -> Entité (création) =====
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientDTO dto);

    // ===== DTO -> Entité existante (modification) =====
    @InheritConfiguration(name = "toEntity")
    void updateEntity(ClientDTO dto, @MappingTarget Client entity);
}
