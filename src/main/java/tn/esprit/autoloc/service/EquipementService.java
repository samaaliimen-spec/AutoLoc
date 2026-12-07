package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementService implements ICrudService<Equipement, Long> {

    private final EquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    // ===== CRUD (entités) =====

    @Override
    public List<Equipement> retrieveAll() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement retrieve(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + id));
    }

    @Override
    public Equipement add(Equipement e) {
        return equipementRepository.save(e);
    }

    @Override
    public Equipement modify(Equipement e) {
        return equipementRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        equipementRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public EquipementDTO getEquipement(Long id) {
        return equipementMapper.toDto(retrieve(id));
    }

    public List<EquipementDTO> getEquipements() {
        return equipementMapper.toDtoList(retrieveAll());
    }

    public EquipementDTO toDTO(Equipement e) {
        return equipementMapper.toDto(e);
    }

    public List<EquipementDTO> toDTOs(List<Equipement> list) {
        return equipementMapper.toDtoList(list);
    }

    public EquipementDTO addEquipement(EquipementDTO dto) {
        Equipement e = equipementMapper.toEntity(dto);
        return equipementMapper.toDto(add(e));
    }

    public EquipementDTO modifyEquipement(EquipementDTO dto) {
        if (dto.getIdEquipement() == null) {
            throw new IllegalArgumentException("idEquipement est obligatoire pour la modification");
        }
        Equipement e = retrieve(dto.getIdEquipement());
        equipementMapper.updateEntity(dto, e);
        return equipementMapper.toDto(modify(e));
    }
}
