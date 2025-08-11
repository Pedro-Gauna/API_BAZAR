package com.example.API_Bazar.service;

import com.example.API_Bazar.dto.ClienteMayorVentaDTO;
import com.example.API_Bazar.dto.VentaRequestDTO;
import com.example.API_Bazar.model.Producto;
import com.example.API_Bazar.model.Venta;

import java.time.LocalDate;
import java.util.List;

public interface IVentaService {

    public String saveVenta(VentaRequestDTO dto);

    public List<Venta> getVentas();

    public Venta findVenta(Long codigo_venta);

    public String deleteVenta(Long codigo_venta);

    public Venta editVenta(Venta venta);

    public List<Producto>getListaProductos(Long id_venta);

    public String cantidadVentas(LocalDate fecha_venta);

    public ClienteMayorVentaDTO getMayorVenta();
}
