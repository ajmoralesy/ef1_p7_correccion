package ec.edu.uce.pa.grupo.p2.vehiculos.application;

import java.util.List;

import ec.edu.uce.pa.grupo.p2.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.p2.vehiculos.domain.repository.VehiculoRepository;
import ec.edu.uce.pa.grupo.p2.vehiculos.infraestructure.interceptor.Auditar;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    @Auditar
    public void insertar(Vehiculo vehiculo) {
        this.vehiculoRepository.insertar(vehiculo);
    }

    @Auditar
    public Vehiculo consultar(Integer id) {
        return this.vehiculoRepository.consultar(id);
    }

    @Auditar
    public void actualizar(Vehiculo vehiculo) {
        this.vehiculoRepository.actualizar(vehiculo);
    }

    @Auditar
    public void eliminar(Integer id) {
        this.vehiculoRepository.eliminar(id);
    }

    public Vehiculo buscarPorPlaca(String placa) {
        return this.vehiculoRepository.buscarPorPlaca(placa);
    }

    public List<Vehiculo> buscarPorPrecio(Double precio) {
        return this.vehiculoRepository.buscarPorPrecio(precio);
    }

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precio) {
        return this.vehiculoRepository.buscarPorFiltros(marca, modelo, anioFabricacion, precio);
    }

}
