package com.example.API_Bazar.service;

import com.example.API_Bazar.model.Cliente;

import java.util.List;

public interface IClienteService {

    public String saveCliente(Cliente cliente);

    public List<Cliente> getClientes();

    public Cliente findCliente(Long id_cliente);

    public String deleteCliente(Long id_cliente);

    public Cliente editCliente(Cliente cliente);

}
