package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.validation.VehiculeValidator;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeService implements ICrudService<Vehicule, Long> {

    private final VehiculeRepository vehiculeRepository;
    private final VehiculeValidator vehiculeValidator;
    private final JournalisationService journalisation;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    // ===== CRUD (entités) =====

    @Override
    public List<Vehicule> retrieveAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule retrieve(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable : " + id));
    }

    @Override
    public Vehicule add(Vehicule v) {
        vehiculeValidator.valider(v);
        Vehicule saved = vehiculeRepository.save(v);
        journalisation.info("Ajout du véhicule {}", saved.getImmatriculation());
        return saved;
    }

    @Override
    public Vehicule modify(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public void remove(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // ===== Méthodes DTO (chapitre DTO + Validation) =====

    public VehiculeDTO getVehicule(Long id) {
        return vehiculeMapper.toDto(retrieve(id));
    }

    public List<VehiculeDTO> getVehicules() {
        return vehiculeMapper.toDtoList(retrieveAll());
    }

    public VehiculeDTO toDTO(Vehicule v) {
        return vehiculeMapper.toDto(v);
    }

    public List<VehiculeDTO> toDTOs(List<Vehicule> list) {
        return vehiculeMapper.toDtoList(list);
    }

    public VehiculeDTO addVehicule(VehiculeDTO dto) {
        Vehicule v = vehiculeMapper.toEntity(dto);
        return vehiculeMapper.toDto(add(v));
    }

    public VehiculeDTO modifyVehicule(VehiculeDTO dto) {
        if (dto.getIdVehicule() == null) {
            throw new IllegalArgumentException("idVehicule est obligatoire pour la modification");
        }
        Vehicule v = retrieve(dto.getIdVehicule());
        vehiculeMapper.updateEntity(dto, v);
        return vehiculeMapper.toDto(modify(v));
    }

    // DTO construit directement par la requête JPQL
    public List<VehiculeResumeDTO> resumesParVille(String ville) {
        return vehiculeRepository.findResumeByVille(ville);
    }

    // ===== Affectations =====

    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = retrieve(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + idAgence));
        vehicule.setAgence(agence);
        journalisation.info("Véhicule {} affecté à l'agence {}", idVehicule, agence.getVille());
        return vehiculeRepository.save(vehicule);
    }

    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = retrieve(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable : " + idEquipement));
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        boolean dejaPresent = vehicule.getEquipements().stream()
                .anyMatch(e -> e.getIdEquipement().equals(idEquipement));
        if (!dejaPresent) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = retrieve(idVehicule);
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
        }
        return vehiculeRepository.save(vehicule);
    }

    // ===== Recherches (atelier Keywords) =====

    public List<Vehicule> parMarque(String marque)              { return vehiculeRepository.findByMarque(marque); }
    public List<Vehicule> parCategorie(CategorieVehicule c)     { return vehiculeRepository.findByCategorie(c); }
    public List<Vehicule> disponibles()                         { return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE); }
    public List<Vehicule> marqueContient(String texte)          { return vehiculeRepository.findByMarqueContainingIgnoreCase(texte); }
    public List<Vehicule> modeleCommencePar(String prefixe)     { return vehiculeRepository.findByModeleStartingWithIgnoreCase(prefixe); }
    public List<Vehicule> tarifSuperieurA(BigDecimal seuil)     { return vehiculeRepository.findByTarifJournalierGreaterThan(seuil); }
    public List<Vehicule> tarifInferieurA(BigDecimal seuil)     { return vehiculeRepository.findByTarifJournalierLessThan(seuil); }
    public List<Vehicule> tarifSuperieurOuEgalA(BigDecimal s)   { return vehiculeRepository.findByTarifJournalierGreaterThanEqual(s); }
    public List<Vehicule> parMarqueEtStatut(String m, StatutVehicule s) { return vehiculeRepository.findByMarqueAndStatut(m, s); }
    public List<Vehicule> parCategorieOu(CategorieVehicule c1, CategorieVehicule c2) { return vehiculeRepository.findByCategorieOrCategorie(c1, c2); }
    public List<Vehicule> parMarqueTarifInferieur(String m, BigDecimal seuil) { return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(m, seuil); }
    public List<Vehicule> disponiblesTarifCroissant()           { return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE); }
    public List<Vehicule> tousTarifDecroissant()                { return vehiculeRepository.findAllByOrderByTarifJournalierDesc(); }
    public List<Vehicule> vehiculesParAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }
}