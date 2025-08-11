package com.example.API_Bazar.service;

import com.example.API_Bazar.model.Producto;
import com.example.API_Bazar.repository.IProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private IProductoRepository productoRepo;

    @Override
    public String saveProducto(Producto producto) {
        productoRepo.save(producto);
        return "Producto guardado con exito.";
    }

    @Override
    public List<Producto> getProductos() {
        return productoRepo.findAll();
    }

    @Override
    public Producto findProducto(Long codigo_producto) {
        return productoRepo.findById(codigo_producto).orElse(null);
    }

    @Override
    public String deleteProducto(Long codigo_producto) {
        productoRepo.deleteById(codigo_producto);
        return "Producto borrado con exito.";
    }

    @Override
    public Producto editProducto(Producto producto,
                                 String nombre, String marca,
                                 double costo, double cantidad_disponible){
        producto.setNombre(nombre);
        producto.setMarca(marca);
        producto.setCosto(costo);
        producto.setCantidad_disponible(cantidad_disponible);
        this.saveProducto(producto);
        return this.findProducto(producto.getCodigo_producto());
    }

    //4- Implementacion para el punto 4, traer productos con un stock menor a 5.
    @Override
    public List<Producto> faltaStock() {
        List<Producto> listaProductos = this.getProductos();
        List<Producto> listaFaltaStock = new ArrayList<>();

        for(Producto producto : listaProductos){
            if(producto.getCantidad_disponible() < 5){
                listaFaltaStock.add(producto);
            }
        }
        return listaFaltaStock;
    }
}
