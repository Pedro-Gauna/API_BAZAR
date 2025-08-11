package com.example.API_Bazar.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class VentaRequestDTO {
    private List<Long> idsProductos;  //IDs del producto vendido
    private Long idCliente;           //ID del cliente

    public VentaRequestDTO() {
    }

    public VentaRequestDTO(List<Long> idsProductos, Long idCliente) {
        this.idsProductos = idsProductos;
        this.idCliente = idCliente;
    }
}
