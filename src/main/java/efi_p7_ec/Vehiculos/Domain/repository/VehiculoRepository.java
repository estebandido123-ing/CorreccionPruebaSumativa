package efi_p7_ec.Vehiculos.Domain.repository;

import java.util.List;

import efi_p7_ec.Vehiculos.Domain.model.Vehiculo;

public interface VehiculoRepository {


    public Vehiculo consultar(Integer id);

    public void insertar(Vehiculo vehiculo);

    public void eliminar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public Vehiculo buscarPorPlaca(String placa);

    public List<Vehiculo> buscarPorPrecio(Double precio);
    
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Double precioMinimo, Double precioMaximo, Integer anioFabricacion);

}
