package ec.edu.uce.pa.grupo.p2.vehiculos.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.uce.pa.grupo.p2.vehiculos.domain.model.Auditoria;
import ec.edu.uce.pa.grupo.p2.vehiculos.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditarInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        String nombreMetodo = context.getMethod().getName();
        Long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        Long fin = System.currentTimeMillis();
        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        auditoria.setDuracionEjecucion(fin - inicio);
        this.auditoriaRepository.insertar(auditoria);

        return resultado;
    }

}
