package com.example.Custmore.service;

import com.example.Custmore.dto.ClientRequest;
import com.example.Custmore.entity.Client;
import com.example.Custmore.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    public Client getById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + id));
    }

    public List<Client> getActive() {
        return clientRepository.findByIsActive(true);
    }

    @Transactional
    public Client create(ClientRequest request) {
        Client client = Client.builder()
                .name(request.getName())
                .email(request.getEmail())
                .dateOfJoining(request.getDateOfJoining())
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();
        return clientRepository.save(client);
    }

    @Transactional
    public Client update(Long id, ClientRequest request) {
        Client client = getById(id);
        if (request.getName() != null) client.setName(request.getName());
        if (request.getEmail() != null) client.setEmail(request.getEmail());
        if (request.getDateOfJoining() != null) client.setDateOfJoining(request.getDateOfJoining());
        if (request.getIsActive() != null) client.setIsActive(request.getIsActive());
        return clientRepository.save(client);
    }

    public void delete(Long id) {
        clientRepository.deleteById(id);
    }
}
