package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.EmployeRepository;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeService implements ICrudService<Employe, Long> {

    private final EmployeRepository employeRepository;
    private final EmployeMapper employeMapper;
    private final AgenceRepository agenceRepository;

    // ===== CRUD (entités) =====

    @Override
    public List<Employe> retrieveAll() {
        return employeRepository.findAll();
    }

    @Override
    public Employe retrieve(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe introuvable : " + id));
    }

    @Override
    public Employe add(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public Employe modify(Employe e) {
        return employeRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        employeRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public EmployeDTO getEmploye(Long id) {
        return employeMapper.toDto(retrieve(id));
    }

    public List<EmployeDTO> getEmployes() {
        return employeMapper.toDtoList(retrieveAll());
    }

    public EmployeDTO toDTO(Employe e) {
        return employeMapper.toDto(e);
    }

    public List<EmployeDTO> toDTOs(List<Employe> list) {
        return employeMapper.toDtoList(list);
    }

    public EmployeDTO addEmploye(EmployeDTO dto) {
        Employe e = employeMapper.toEntity(dto);
        return employeMapper.toDto(add(e));
    }

    public EmployeDTO modifyEmploye(EmployeDTO dto) {
        if (dto.getIdEmploye() == null) {
            throw new IllegalArgumentException("idEmploye est obligatoire pour la modification");
        }
        Employe e = retrieve(dto.getIdEmploye());
        employeMapper.updateEntity(dto, e);
        return employeMapper.toDto(modify(e));
    }

    // ===== Mutation : désaffecter puis affecter =====

    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = retrieve(idEmploye);
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = retrieve(idEmploye);
        if (employe.getAgence() != null) {
            throw new IllegalStateException("L'employé " + idEmploye
                    + " est déjà affecté à l'agence " + employe.getAgence().getIdAgence()
                    + " : il faut d'abord le désaffecter");
        }
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new IllegalArgumentException("Agence introuvable : " + idAgence));
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }
}
