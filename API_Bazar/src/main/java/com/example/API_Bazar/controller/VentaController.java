package com.example.API_Bazar.controller;

import com.example.API_Bazar.dto.ClienteMayorVentaDTO;
import com.example.API_Bazar.dto.VentaRequestDTO;
import com.example.API_Bazar.model.Producto;
import com.example.API_Bazar.model.Venta;
import com.example.API_Bazar.service.IVentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class VentaController {

    @Autowired
    private IVentaService ventaService;



    @Operation(
            summary = "Crear venta.",
            description = "Crea una venta a partir de un DTO, donde recibe el Id del cliente" +
                    " y los ids de los productos."
    )
    @ApiResponse(responseCode = "201", description = "Venta creada.")
    @ApiResponse(responseCode = "400", description = "solicitud no entendida por el servidor o faltan datos.")
    //3- Crud Completo de ventas
    @PostMapping("/venta/crear")
    public String saveVenta(@RequestBody VentaRequestDTO dto){
        return ventaService.saveVenta(dto);
    }

    @Operation(
            summary = "Traer todas las ventas.",
            description = "Busca todas las ventas registradas en la base de datos y las devuelve"
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron ventas.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @GetMapping("/ventas")
    public List<Venta> getVentas(){
        return ventaService.getVentas();
    }

    @Operation(
            summary = "Obtener venta por ID",
            description = "Devuelve una venta específica buscando por su ID."
    )
    @ApiResponse(responseCode = "200", description = "Venta encontrada")
    @ApiResponse(responseCode = "404", description = "Venta no encontrada")
    @GetMapping("/ventas/id/{id_venta}")
    public Venta getVenta(
            @Parameter (description = "ID de la venta", example = "5")
            @PathVariable Long id_venta){
        return ventaService.findVenta(id_venta);
    }

    @Operation(
            summary = "Eliminar venta con ID",
            description = "Busca la venta por su ID y la elimina."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron ventas.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @DeleteMapping("/ventas/eliminar/{id_venta}")
    public String deleteVenta(@PathVariable Long id_venta){
        return ventaService.deleteVenta(id_venta);
    }

    @Operation(
            summary = "Editar venta.",
            description = "Busca una venta por ID para editar alguno de sus datos o todos."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron ventas.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @PutMapping("/ventas/editar/{id_venta}")
    public Venta editVenta(@PathVariable Long id_venta){
        Venta venta = ventaService.findVenta(id_venta);
        return ventaService.editVenta(venta);
    }
    //Finalizacion del Crud de Ventas

    @Operation(
            summary = "traer productos de una ventas.",
            description = "Obtiene la lista de todos los productos que pertenecen a una venta"
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron productos.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    //5- Obtener la lista de productos de una determinada venta
    @GetMapping("/ventas/productos/{codigo_venta}")
    public List<Producto> getListaProductos(@PathVariable Long codigo_venta){
        return ventaService.getListaProductos(codigo_venta);
    }

    //6- Obtener la sumatoria del monto y tambien cantidad total de ventas de un determinado dia.
    @Operation(
            summary = "Obtener ventas por fecha",
            description = "Devuelve la sumatoria del monto y la cantidad total de ventas realizadas" +
                    " en una fecha específica."
    )
    @ApiResponse(responseCode = "200", description = "Consulta exitosa")
    @ApiResponse(responseCode = "400", description = "Formato de fecha inválido")
    @GetMapping("/ventas/fecha/{fecha_venta}")
    public String getListaVentas(
        @Parameter(description = "Fecha de las ventas en formato: YYYY-MM-DD", example = "2025-08-07")
        @PathVariable ("fecha_venta")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha_venta) {
        return ventaService.cantidadVentas(fecha_venta);
    }

    //7- Obtener los datos de la venta mas alta.
    @Operation(
            summary = "Obtener mayor venta.",
            description = "Busca la venta con el costo total de la compra mas alto."
    )
    @ApiResponse(responseCode = "200", description = "Solicitud exitosa.")
    @ApiResponse(responseCode = "404", description = "No se encontraron ventas.")
    @ApiResponse(responseCode = "500", description = "Error del servidor, no puede devolver la respuesta.")
    @GetMapping("/ventas/mayor_venta")
    public ClienteMayorVentaDTO getMayorVenta(){
        return ventaService.getMayorVenta();
    }

}
