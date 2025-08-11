package com.example.API_Bazar.controller;

import com.example.API_Bazar.model.Cliente;
import com.example.API_Bazar.service.IClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    //2- Crud completo de Clientes
    @Operation(
            summary = "Crear Cliente.",
            description = "Creación de un nuevo cliente."
    )
    @ApiResponse(responseCode = "201", description = "Cliente creado.")
    @ApiResponse(responseCode = "404", description = "Error de consulta o puede faltar algun dato.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @PostMapping("/clientes/crear")
    public String saveCliente(@RequestBody Cliente cliente){
        return clienteService.saveCliente(cliente);
    }

    @Operation(
            summary = "Traer todos los Clientes.",
            description = "Busca en la BD a todos los clientes y los devuelve."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron clientes.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @GetMapping("/clientes")
    public List<Cliente> getClientes(){
        return clienteService.getClientes();
    }

    @Operation(
            summary = "Buscar Cliente por ID",
            description = "Busca a un cliente en especifico por su ID."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron clientes.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @GetMapping("/clientes/{id_cliente}")
    public Cliente getCliente(@PathVariable Long id_cliente){
        return clienteService.findCliente(id_cliente);
    }

    @Operation(
            summary = "Eliminar Cliente.",
            description = "Busca a un Cliente por su ID para eliminarlo/borrarlo de la BD."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron clientes.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @DeleteMapping("/clientes/eliminar/{id_cliente}")
    public String deleteCliente(@PathVariable Long id_cliente){
        return clienteService.deleteCliente(id_cliente);
    }

    @Operation(
            summary = "Editar Cliente.",
            description = "Busca a un Cliente por ID para editar alguno de sus datos o todos."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron ventas.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @PutMapping("/clientes/editar/{id_cliente}")
    public Cliente editCliente(@PathVariable Long id_cliente){
        Cliente cliente = clienteService.findCliente(id_cliente);
        return clienteService.editCliente(cliente);
    }

    //Finalizacion del Crud de Clientes


}
