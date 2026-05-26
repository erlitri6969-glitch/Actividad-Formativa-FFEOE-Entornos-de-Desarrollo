package empleados.service;

import empleados.model.Empleado;
import empleados.repository.EmpleadoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private EmpleadoService empleadoService;

    @Test
    void testGuardarEmpleadoCorrecto() {
        // Preparación (Given)
        Empleado empleado = new Empleado("Juan", "Ventas", 2000.0);
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(empleado);

        // Ejecución (When)
        Empleado guardado = empleadoService.guardar(empleado);

        // Verificación (Then)
        assertNotNull(guardado);
        assertEquals("Juan", guardado.getNombre());
        verify(empleadoRepository, times(1)).save(empleado);
    }

    @Test
    void testGuardarEmpleadoConErrorEnNombre() {
        // Preparación
        Empleado empleado = new Empleado("", "IT", 3000.0);

        // Ejecución y Verificación
        assertThrows(IllegalArgumentException.class, () -> {
            empleadoService.guardar(empleado);
        });
        
        // No debería llamar al repositorio si falla la validación
        verify(empleadoRepository, never()).save(any());
    }

    @Test
    void testGuardarEmpleadoConSalarioNegativo() {
        // Preparación
        Empleado empleado = new Empleado("Ana", "RRHH", -100.0);

        // Ejecución y Verificación
        assertThrows(IllegalArgumentException.class, () -> {
            empleadoService.guardar(empleado);
        });
    }
}
