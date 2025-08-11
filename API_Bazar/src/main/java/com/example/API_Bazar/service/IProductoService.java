package com.example.API_Bazar.service;

import com.example.API_Bazar.model.Producto;

import java.util.List;

public interface IProductoService {

    public String saveProducto(Producto producto);

    public List<Producto> getProductos();

    public Producto findProducto(Long codigo_producto);

    public String deleteProducto(Long codigo_producto);

    public Producto editProducto(Producto producto,
                                 String nombre, String marca,
                                 double costo, double cantidad_disponible);

    public List<Producto> faltaStock();
}
