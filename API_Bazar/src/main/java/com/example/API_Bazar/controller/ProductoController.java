package com.example.API_Bazar.controller;

import com.example.API_Bazar.model.Producto;
import com.example.API_Bazar.service.IProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductoController {

    @Autowired
    private IProductoService productoService;

    //1- Crud completo de Productos
    @Operation(
            summary = "Crear Producto.",
            description = "Creacion de un nuevo Producto."
    )
    @ApiResponse(responseCode = "201", description = "Producto creado.")
    @ApiResponse(responseCode = "404", description = "Error en la solicitud, podrian faltar datos o datos nulos.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @PostMapping("/productos/crear")
    public String saveProducto(@RequestBody Producto producto){
        return productoService.saveProducto(producto);
    }

    @Operation(
            summary = "Traer todos los Productos.",
            description = "Busca todos los productos en la BD y los devuelve."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron Productos.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @GetMapping("/productos")
    public List<Producto> getProductos(){
        return productoService.getProductos();
    }

    @Operation(
            summary = "Buscar un Producto por ID.",
            description = "Busca un Producto por ID y lo devuelve."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron Productos con ese ID.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @GetMapping("/productos/{id_producto}")
    public Producto getProducto(@PathVariable Long id_producto){
        return productoService.findProducto(id_producto);
    }

    @Operation(
            summary = "Eliminar Producto.",
            description = "Busca un Producto por ID para eliminarlo/borrarlo."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron Productos con ese ID.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @DeleteMapping("/clientes/eliminar/{id_producto}")
    public String deleteProducto(@PathVariable Long id_producto){
        return productoService.deleteProducto(id_producto);
    }

    @Operation(
            summary = "Editar Producto.",
            description = "Busca un Producto por ID para editar alguno de sus datos o todos."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron Productos con ese ID.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @PutMapping("/productos/editar/{id_producto}")
    public Producto editProducto(@PathVariable Long id_producto,
                                 @RequestParam(name = "nombre",required = false) String nombre,
                                 @RequestParam(name = "marca",required = false) String marca,
                                 @RequestParam(name = "costo", required = false) double costo,
                                 @RequestParam(name = "cantidad_disponible",required = false)double cantidad_disponible){

        Producto producto = productoService.findProducto(id_producto);
        return productoService.editProducto(producto,nombre,marca,costo,cantidad_disponible);
    }

    //Finalizacion del Crud de productos

    @Operation(
            summary = "Buscar Productos con un stock menor a 5.",
            description = "Busca todos los Productos que tengan una cantidad disponible/stock menor a 5 unidades."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron Productos.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    //4- Obtener todos los productos cuyo stock sea menor a 5.
    @GetMapping("/productos/falta_stock")
    public List<Producto> getFaltaStock(){
        return productoService.faltaStock();
    }

}
