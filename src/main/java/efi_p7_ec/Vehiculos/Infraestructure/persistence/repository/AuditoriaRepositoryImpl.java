package efi_p7_ec.Vehiculos.Infraestructure.persistence.repository;

import efi_p7_ec.Vehiculos.Domain.model.Auditoria;
import efi_p7_ec.Vehiculos.Domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {
    private EntityManager entityManager;

    @Override
    public void insertar(Auditoria auditoria) {
        entityManager.persist(auditoria);
    }

}
