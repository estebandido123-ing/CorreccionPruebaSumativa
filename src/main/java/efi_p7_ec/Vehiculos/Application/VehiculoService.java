package efi_p7_ec.Vehiculos.Application;

import java.util.List;

import java.util.List;

import efi_p7_ec.Vehiculos.Domain.model.Vehiculo;
import efi_p7_ec.Vehiculos.Infraestructure.Interceptor.Auditar;
import efi_p7_ec.Vehiculos.Infraestructure.persistence.repository.VehiculoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl vehiculoRepository;

    @Auditar
    public Vehiculo consultar(Integer id){
        return this.vehiculoRepository.consultar(id);

    }

    public void insertar(Vehiculo vehiculo){
        this.vehiculoRepository.insertar(vehiculo);
    }

    public void eliminar(Integer id){
        this.vehiculoRepository.eliminar(id);
    }

    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.actualizar(vehiculo);
    }

    public Vehiculo buscarPorPlaca(String placa){

        return this.vehiculoRepository.buscarPorPlaca(placa);
    }

    public List<Vehiculo> buscarPorPrecio(Double precio){

        return this.vehiculoRepository.buscarPorPrecio(precio);
    }

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precioMinimo, Double precioMaximo){

        return this.vehiculoRepository.buscarPorFiltros(marca, modelo, precioMaximo, precioMinimo, anioFabricacion);
    }


    

}
