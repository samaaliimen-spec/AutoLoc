package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.dto.StatAgenceDTO;
import tn.esprit.autoloc.web.mapper.AgenceMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AgenceService implements ICrudService<Agence, Long> {

    private final AgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    // ===== CRUD (entités) =====

    @Override
    public List<Agence> retrieveAll() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence retrieve(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + id));
    }

    @Override
    public Agence add(Agence e) {
        return agenceRepository.save(e);
    }

    @Override
    public Agence modify(Agence e) {
        return agenceRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        agenceRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public AgenceDTO getAgence(Long id) {
        return agenceMapper.toDto(retrieve(id));
    }

    public List<AgenceDTO> getAgences() {
        return agenceMapper.toDtoList(retrieveAll());
    }

    public AgenceDTO toDTO(Agence e) {
        return agenceMapper.toDto(e);
    }

    public List<AgenceDTO> toDTOs(List<Agence> list) {
        return agenceMapper.toDtoList(list);
    }

    public AgenceDTO addAgence(AgenceDTO dto) {
        Agence e = agenceMapper.toEntity(dto);
        return agenceMapper.toDto(add(e));
    }

    public AgenceDTO modifyAgence(AgenceDTO dto) {
        if (dto.getIdAgence() == null) {
            throw new IllegalArgumentException("idAgence est obligatoire pour la modification");
        }
        Agence e = retrieve(dto.getIdAgence());
        agenceMapper.updateEntity(dto, e);
        return agenceMapper.toDto(modify(e));
    }

    // ===== Recherches (atelier Keywords) =====

    public List<Agence> parVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    public List<Agence> nomSeTerminePar(String suffixe) {
        return agenceRepository.findByNomEndingWithIgnoreCase(suffixe);
    }
    public List<StatAgenceDTO> nbVehiculesParAgence() {
        return agenceRepository.countVehiculesByAgence().stream()
                .map(r -> new StatAgenceDTO((Long) r[0], (String) r[1], (Long) r[2]))
                .collect(Collectors.toList());
    }
}
