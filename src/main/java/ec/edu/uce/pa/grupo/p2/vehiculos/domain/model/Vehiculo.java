package ec.edu.uce.pa.grupo.p2.vehiculos.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
@NamedNativeQuery(name = "Vehiculo.buscarPorPrecioSuperior", query = "SELECT * FROM vehiculos WHERE vh_precio > :precio", resultClass = Vehiculo.class)
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "vh_seq", sequenceName = "vh_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vh_seq")
    @Column(name = "vh_id")
    private Integer id;

    @Column(name = "vh_placa")
    private String placa;
    @Column(name = "vh_marca")
    private String marca;
    @Column(name = "vh_precio")
    private Double precio;
    @Column(name = "vh_anio_fabricacion")
    private Integer anioFabricacion;
    @Column(name = "vh_fecha_registro")
    private LocalDateTime fechaRegistro;
    @Column(name = "vh_modelo")
    private String modelo;

    public Vehiculo() {
    }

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

    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", precio=" + precio
                + ", anioFabricacion=" + anioFabricacion + ", fechaRegistro=" + fechaRegistro + "]";
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    

}