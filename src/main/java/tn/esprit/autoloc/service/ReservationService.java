package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.mapper.ReservationMapper;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService implements ICrudService<Reservation, Long> {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ContratRepository contratRepository;

    // ===== CRUD (entités) =====

    @Override
    public List<Reservation> retrieveAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieve(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable : " + id));
    }

    @Override
    public Reservation add(Reservation e) {
        return reservationRepository.save(e);
    }

    @Override
    public Reservation modify(Reservation e) {
        return reservationRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        reservationRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public ReservationDTO getReservation(Long id) {
        return reservationMapper.toDto(retrieve(id));
    }

    public List<ReservationDTO> getReservations() {
        return reservationMapper.toDtoList(retrieveAll());
    }

    public ReservationDTO toDTO(Reservation e) {
        return reservationMapper.toDto(e);
    }

    public List<ReservationDTO> toDTOs(List<Reservation> list) {
        return reservationMapper.toDtoList(list);
    }

    public ReservationDTO addReservation(ReservationDTO dto) {
        Reservation e = reservationMapper.toEntity(dto);
        lierRelations(e, dto);
        return reservationMapper.toDto(add(e));
    }

    public ReservationDTO modifyReservation(ReservationDTO dto) {
        if (dto.getIdReservation() == null) {
            throw new IllegalArgumentException("idReservation est obligatoire pour la modification");
        }
        Reservation e = retrieve(dto.getIdReservation());
        reservationMapper.updateEntity(dto, e);
        lierRelations(e, dto);
        return reservationMapper.toDto(modify(e));
    }

    private void lierRelations(Reservation e, ReservationDTO dto) {
        e.setClient(clientRepository.findById(dto.getIdClient())
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable : " + dto.getIdClient())));
        e.setVehicule(vehiculeRepository.findById(dto.getIdVehicule())
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable : " + dto.getIdVehicule())));
        if (dto.getIdContrat() != null) {
            e.setContrat(contratRepository.findById(dto.getIdContrat())
                    .orElseThrow(() -> new IllegalArgumentException("Contrat introuvable : " + dto.getIdContrat())));
        }
    }

    // ===== Recherches (atelier Keywords) =====

    public List<Reservation> debutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    public List<Reservation> finAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
    public List<Reservation> reservationsParClient(Long idClient) {
        return reservationRepository.getReservationsByClient(idClient);
    }
}
