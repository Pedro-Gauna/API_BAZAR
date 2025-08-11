package com.example.API_Bazar.dto;

import com.example.API_Bazar.model.Producto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class ClienteMayorVentaDTO {
    private Long codigo_venta;
    private double total;
    private List<Producto>cantidadProductos;
    private String nombreCliente;
    private String apellidoCliente;

    public ClienteMayorVentaDTO() {
    }

    public ClienteMayorVentaDTO(Long codigo_venta, double total, List<Producto> cantidadProductos, String nombreCliente, String apellidoCliente) {
        this.codigo_venta = codigo_venta;
        this.total = total;
        this.cantidadProductos = cantidadProductos;
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
    }
}
