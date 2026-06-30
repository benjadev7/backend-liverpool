package com.benjamin.liverpool.clientes_api.domain.ports.in;

import com.benjamin.liverpool.clientes_api.domain.models.Client;

import java.util.List;

public interface ClientUserCase {
    Client createClient(Client client);
    Client updateClient(String id, Client client);
    Client deleteClient(String id);
    Client findClient(String id);
    List<Client> findAll();
}
