package ec.edu.uce.pa.grupo.p2.vehiculos.domain.repository;

import java.util.List;


import ec.edu.uce.pa.grupo.p2.vehiculos.domain.model.Vehiculo;


public interface VehiculoRepository {

    public void insertar(Vehiculo vehiculo);

    public Vehiculo consultar(Integer id);

    public void actualizar(Vehiculo vehiculo);

    public void eliminar(Integer id);

    public Vehiculo buscarPorPlaca(String placa);

    public List<Vehiculo> buscarPorPrecio(Double precio);

    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precio);
}