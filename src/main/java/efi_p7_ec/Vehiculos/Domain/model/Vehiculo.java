package efi_p7_ec.Vehiculos.Domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "vehiculos")
@Entity
@NamedNativeQuery(
    name = "Vehiculo.buscarPorPrecioSuperior",
    query = "SELECT * FROM vehiculos v WHERE "
            + "(:precioMinimo IS NULL OR v.vehi_precio >= :precioMinimo) AND "
            + "(:precioMaximo IS NULL OR v.vehi_precio <= :precioMaximo)",
    resultClass = Vehiculo.class
)

public class Vehiculo {


    @Id
    @SequenceGenerator(name = "seq_vehiculos", sequenceName = "seq_vehiculos", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_vehiculos")
    @Column(name = "vehi_id")
    private Integer id;
    
    @Column(name = "vehi_placa")
    private String placa;

    @Column(name = "vehi_marca")
    private String marca;

    @Column(name = "vehi_precio")
    private Double precio;

    @Column(name = "vehi_modelo")
    private String modelo;

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    @Column(name = "vehi_anio_fabricacion")
    private Integer anioFabricacion;

    @Column(name = "vehi_fecha_registro")
    private LocalDateTime fechaRegistro;

    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public Double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    public Integer getAnioFabricacion() {
        return anioFabricacion;
    }
    public void setAnioFabricacion(Integer anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    

}
