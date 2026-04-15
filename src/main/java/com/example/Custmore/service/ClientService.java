package com.example.Custmore.service;

import com.example.Custmore.entity.Client;
import java.util.List;
import java.util.Optional;

public interface ClientService {
    Client saveClient(Client client);
    Optional<Client> getClientById(Long id);
    List<Client> getAllClients();
    void deleteClient(Long id);
}
