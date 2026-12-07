package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.web.dto.StatClientDTO;
import tn.esprit.autoloc.web.mapper.ClientMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService implements ICrudService<Client, Long> {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    // ===== CRUD (entités) =====

    @Override
    public List<Client> retrieveAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client retrieve(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + id));
    }

    @Override
    public Client add(Client e) {
        return clientRepository.save(e);
    }

    @Override
    public Client modify(Client e) {
        return clientRepository.save(e);
    }

    @Override
    public void remove(Long id) {
        clientRepository.deleteById(id);
    }

    // ===== Méthodes DTO (MapStruct) =====

    public ClientDTO getClient(Long id) {
        return clientMapper.toDto(retrieve(id));
    }

    public List<ClientDTO> getClients() {
        return clientMapper.toDtoList(retrieveAll());
    }

    public ClientDTO toDTO(Client e) {
        return clientMapper.toDto(e);
    }

    public List<ClientDTO> toDTOs(List<Client> list) {
        return clientMapper.toDtoList(list);
    }

    public ClientDTO addClient(ClientDTO dto) {
        Client e = clientMapper.toEntity(dto);
        return clientMapper.toDto(add(e));
    }

    public ClientDTO modifyClient(ClientDTO dto) {
        if (dto.getIdClient() == null) {
            throw new IllegalArgumentException("idClient est obligatoire pour la modification");
        }
        Client e = retrieve(dto.getIdClient());
        clientMapper.updateEntity(dto, e);
        return clientMapper.toDto(modify(e));
    }
    public List<StatClientDTO> nbReservationsParClient() {
        return clientRepository.countReservationsByClient().stream()
                .map(r -> new StatClientDTO((Long) r[0], (String) r[1], (String) r[2], (Long) r[3]))
                .collect(Collectors.toList());
    }
}
