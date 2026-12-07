package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.mapper.ContratMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratService implements ICrudService<Contrat, Long> {

    private final ContratRepository contratRepository;
    private final ContratMapper contratMapper;

    // ===== CRUD (entités) =====

    @Override
    public List<Contrat> retrieveAll() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat retrieve(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat introuvable : " + id));
    }

    @Override
    public Contrat add(Contrat e) {
        return contratRepository.save(e);
    }

    @Override
    public Contrat modify(Contrat e) {
        return contratRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        contratRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public ContratDTO getContrat(Long id) {
        return contratMapper.toDto(retrieve(id));
    }

    public List<ContratDTO> getContrats() {
        return contratMapper.toDtoList(retrieveAll());
    }

    public ContratDTO toDTO(Contrat e) {
        return contratMapper.toDto(e);
    }

    public List<ContratDTO> toDTOs(List<Contrat> list) {
        return contratMapper.toDtoList(list);
    }

    public ContratDTO addContrat(ContratDTO dto) {
        Contrat e = contratMapper.toEntity(dto);
        return contratMapper.toDto(add(e));
    }

    public ContratDTO modifyContrat(ContratDTO dto) {
        if (dto.getIdContrat() == null) {
            throw new IllegalArgumentException("idContrat est obligatoire pour la modification");
        }
        Contrat e = retrieve(dto.getIdContrat());
        contratMapper.updateEntity(dto, e);
        return contratMapper.toDto(modify(e));
    }
}
