package efi_p7_ec.Vehiculos.Infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;

import efi_p7_ec.Vehiculos.Domain.model.Vehiculo;
import efi_p7_ec.Vehiculos.Domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
    public Vehiculo consultar(Integer id) {
        return entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void insertar(Vehiculo vehiculo) {
        entityManager.persist(vehiculo);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.consultar(id));
    }


    @Override
    public void actualizar(Vehiculo vehiculo) {
        entityManager.merge(vehiculo);
    }

    @Override
    public Vehiculo buscarPorPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("SELECT * FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);
        return query.getSingleResult();
    }

    @Override
    public List<Vehiculo> buscarPorPrecio(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager.createNamedQuery("Vehiculo.buscarPorPrecioSuperior", Vehiculo.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    @Override
    public List<Vehiculo> buscarPorFiltros(String marca, String modelo, Double precioMinimo, Double precioMaximo, Integer anioFabricacion) {

        CriteriaBuilder criteriaBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteriaquery = criteriaBuilder.createQuery(Vehiculo.class);

        Root<Vehiculo> root = criteriaquery.from(Vehiculo.class);

        List<Predicate> predicates = new ArrayList<>();

        if(marca != null && !marca.isEmpty()) {
            Predicate conditionMarca = criteriaBuilder.equal(root.get("marca"), marca);
            predicates.add(conditionMarca);
        }
        if(modelo != null && !modelo.isEmpty()) {
            Predicate conditionModelo = criteriaBuilder.equal(root.get("modelo"), "%" + modelo);
            predicates.add(conditionModelo);
        }

        if(anioFabricacion != null) {
            Predicate conditionAnioFabricacion = criteriaBuilder.equal(root.get("anioFabricacion"), anioFabricacion);
            predicates.add(conditionAnioFabricacion);
        }

        if(precioMaximo != null) {
            Predicate conditionPrecioMaximo = criteriaBuilder.lessThanOrEqualTo(root.get("precio"), precioMaximo);
            predicates.add(conditionPrecioMaximo);
        }

        if (!predicates.isEmpty()) {
            criteriaquery.select(root).where(predicates.toArray(new Predicate[0]));
        } else {
            criteriaquery.select(root);
        }

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteriaquery);
        return query.getResultList();
    }

}
