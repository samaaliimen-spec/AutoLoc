package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.PaiementRepository;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.web.mapper.PaiementMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementService implements ICrudService<Paiement, Long> {

    private final PaiementRepository paiementRepository;
    private final PaiementMapper paiementMapper;
    private final ContratRepository contratRepository;

    // ===== CRUD (entités) =====

    @Override
    public List<Paiement> retrieveAll() {
        return paiementRepository.findAll();
    }

    @Override
    public Paiement retrieve(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable : " + id));
    }

    @Override
    public Paiement add(Paiement e) {
        return paiementRepository.save(e);
    }

    @Override
    public Paiement modify(Paiement e) {
        return paiementRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        paiementRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public PaiementDTO getPaiement(Long id) {
        return paiementMapper.toDto(retrieve(id));
    }

    public List<PaiementDTO> getPaiements() {
        return paiementMapper.toDtoList(retrieveAll());
    }

    public PaiementDTO toDTO(Paiement e) {
        return paiementMapper.toDto(e);
    }

    public List<PaiementDTO> toDTOs(List<Paiement> list) {
        return paiementMapper.toDtoList(list);
    }

    public PaiementDTO addPaiement(PaiementDTO dto) {
        Paiement e = paiementMapper.toEntity(dto);
        e.setContrat(trouverContrat(dto.getIdContrat()));
        return paiementMapper.toDto(add(e));
    }

    public PaiementDTO modifyPaiement(PaiementDTO dto) {
        if (dto.getIdPaiement() == null) {
            throw new IllegalArgumentException("idPaiement est obligatoire pour la modification");
        }
        Paiement e = retrieve(dto.getIdPaiement());
        paiementMapper.updateEntity(dto, e);
        e.setContrat(trouverContrat(dto.getIdContrat()));
        return paiementMapper.toDto(modify(e));
    }

    private Contrat trouverContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contrat introuvable : " + id));
    }
}
