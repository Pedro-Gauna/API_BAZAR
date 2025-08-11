package com.example.API_Bazar.service;

import com.example.API_Bazar.model.Cliente;
import com.example.API_Bazar.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService{

    @Autowired
    private IClienteRepository clienteRepo;

    @Override
    public String saveCliente(Cliente cliente) {
        clienteRepo.save(cliente);
        return "Cliente guardado con exito.";
    }

    @Override
    public List<Cliente> getClientes() {
        return clienteRepo.findAll();
    }

    @Override
    public Cliente findCliente(Long id_cliente) {
        return clienteRepo.findById(id_cliente).orElse(null);
    }

    @Override
    public String deleteCliente(Long id_cliente) {
        clienteRepo.deleteById(id_cliente);
        return "Cliente borrado con exito.";
    }

    @Override
    public Cliente editCliente(Cliente cliente) {
        this.saveCliente(cliente);
        return this.findCliente(cliente.getId_cliente());
    }
}
