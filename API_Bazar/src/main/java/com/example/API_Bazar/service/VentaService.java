package com.example.API_Bazar.service;

import com.example.API_Bazar.dto.ClienteMayorVentaDTO;
import com.example.API_Bazar.dto.VentaRequestDTO;
import com.example.API_Bazar.model.Cliente;
import com.example.API_Bazar.model.Producto;
import com.example.API_Bazar.model.Venta;
import com.example.API_Bazar.repository.IClienteRepository;
import com.example.API_Bazar.repository.IProductoRepository;
import com.example.API_Bazar.repository.IVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VentaService implements IVentaService{

    @Autowired
    private IVentaRepository ventaRepo;

    @Autowired
    private IProductoRepository productoRepo;

    @Autowired
    private IClienteRepository clienteRepo;

    @Override
    public String saveVenta(VentaRequestDTO dto){

        //Buscar al cliente
        Cliente cliente = clienteRepo.findById(dto.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        //Buscar productos
        List<Producto> listaProductos = productoRepo.findAllById(dto.getIdsProductos());

        if(listaProductos.size() != dto.getIdsProductos().size()){
            throw new RuntimeException("Uno o mas productos no existen");
        }

        double total = 0;
        for(Producto producto: listaProductos){
            if(producto.getCantidad_disponible() <= 0){
                throw new RuntimeException("Producto sin stock" + producto.getNombre());
            }

            total += producto.getCosto();
            producto.setCantidad_disponible(producto.getCantidad_disponible() -1);
        }
        //Guardar los productos actualizados
        productoRepo.saveAll(listaProductos);

        //Crear la venta
        Venta venta = new Venta();
        venta.setFecha_venta(LocalDate.now());
        venta.setUnCliente(cliente);
        venta.setTotal(total);

        venta = ventaRepo.save(venta);

        for(Producto product: listaProductos){
            product.setUnaVenta(venta);
        }

        venta.setListaProductos(listaProductos);
        ventaRepo.save(venta);
        return "Venta guardada con exito.";
    }

    @Override
    public List<Venta> getVentas() {
        return ventaRepo.findAll();
    }

    @Override
    public Venta findVenta(Long codigo_venta) {
        return ventaRepo.findById(codigo_venta).orElse(null);
    }

    @Override
    public String deleteVenta(Long codigo_venta) {
        ventaRepo.deleteById(codigo_venta);
        return "Venta borrado con exito.";
    }

    @Override
    public Venta editVenta(Venta venta){
        ventaRepo.save(venta);
        return this.findVenta(venta.getCodigo_venta());
    }

    @Override
    public List<Producto> getListaProductos(Long id_venta){
        Venta venta = this.findVenta(id_venta);
        return venta.getListaProductos();
    }

    @Override
    public String cantidadVentas(LocalDate fecha_venta) {
        int contador = 0;
        double total=0;
        List<Venta> listaVentas = this.getVentas();

        for(Venta venta: listaVentas){
            if(venta.getFecha_venta().isEqual(fecha_venta)){
                total = venta.getTotal();
                contador++;
            }
        }

        return "El monto total es de: " + total + " y la cantidad de ventas del dia es: " + contador;
    }

    @Override
    public ClienteMayorVentaDTO getMayorVenta() {
        double total=0;
        List<Venta> listaVentas = this.getVentas();
        ClienteMayorVentaDTO clienteDTO = new ClienteMayorVentaDTO();

        for(Venta venta: listaVentas){
            if(venta.getTotal() > total){
                total = venta.getTotal();
                clienteDTO.setCodigo_venta(venta.getCodigo_venta());
                clienteDTO.setTotal(total);
                clienteDTO.setCantidadProductos(venta.getListaProductos());
                clienteDTO.setNombreCliente(venta.getUnCliente().getNombre());
                clienteDTO.setApellidoCliente(venta.getUnCliente().getApellido());
            }
        }


        return clienteDTO;
    }
}
