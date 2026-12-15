package ec.edu.uce.pa.grupo.p2.vehiculos.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.pa.grupo.p2.vehiculos.domain.model.Vehiculo;
import ec.edu.uce.pa.grupo.p2.vehiculos.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void insertar(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Vehiculo consultar(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void actualizar(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {
        Vehiculo vehiculo = this.consultar(id);
        this.entityManager.remove(vehiculo);
    }

    @Override
    public Vehiculo buscarPorPlaca(String placa) {
        TypedQuery<Vehiculo> miQuery = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                Vehiculo.class);
        miQuery.setParameter("placa", placa);
        return miQuery.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        TypedQuery<Vehiculo> miQuery = this.entityManager.createNamedQuery("Vehiculo.buscarPorPrecioSuperior",
                Vehiculo.class);
        miQuery.setParameter("precio", precio);
        return miQuery.getResultList();
    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Integer anioFabricacion, Double precio) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> query = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> entidad = query.from(Vehiculo.class);

        List<Predicate> predicados = new ArrayList<>();

        if (marca != null) {
            Predicate condicionMarca = builder.equal(entidad.get("marca"), marca);
            predicados.add(condicionMarca);

        }

        if (modelo != null) {
            Predicate condicionModelo = builder.like(entidad.get("modelo"), "%" + modelo + "%");
            predicados.add(condicionModelo);
        }

        if (anioFabricacion != null) {
            Predicate condicionAnioFabricacion = builder.greaterThanOrEqualTo(entidad.get("anioFabricacion"),
                    anioFabricacion);
            predicados.add(condicionAnioFabricacion);
        }
        if (precio != null) {
            Predicate condicionPrecioMaxima = builder.lessThanOrEqualTo(entidad.get("precio"), precio);
            predicados.add(condicionPrecioMaxima);
        }

        query.select(entidad).where(predicados);
        TypedQuery<Vehiculo> miQuery = this.entityManager.createQuery(query);
        return miQuery.getResultList();

    }

}
