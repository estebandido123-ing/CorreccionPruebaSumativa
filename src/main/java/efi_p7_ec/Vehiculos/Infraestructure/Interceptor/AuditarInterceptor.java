package efi_p7_ec.Vehiculos.Infraestructure.Interceptor;

import java.time.LocalDateTime;

import efi_p7_ec.Vehiculos.Domain.model.Auditoria;
import efi_p7_ec.Vehiculos.Domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;


    public Object auditar(InvocationContext context) throws Exception {
    String nombreMetodo = context.getMethod().getName();
    long tiempoInicio = System.currentTimeMillis();
    Object resultado = context.proceed();
    long tiempoFin = System.currentTimeMillis();

    Auditar auditoria = new Auditar();
    auditoria.setNombreMetodo(nombreMetodo);
    auditoria.setTiempoEjecucion(tiempoFin - tiempoInicio);
    auditoria.setFechaEjecucion(LocalDateTime.now());

      
    return resultado;
    }
}
