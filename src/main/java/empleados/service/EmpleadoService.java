package empleados.service;

import empleados.model.Empleado;
import empleados.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    // Obtener todos los empleados
    public List<Empleado> obtenerTodos() {
        return empleadoRepository.findAll();
    }

    // Obtener un empleado por su ID
    public Optional<Empleado> obtenerPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    // Guardar o crear un empleado
    public Empleado guardar(Empleado empleado) {
        if (empleado.getNombre() == null || empleado.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del empleado no puede estar vacío");
        }
        if (empleado.getSalario() < 0) {
            throw new IllegalArgumentException("El salario no puede ser negativo");
        }
        return empleadoRepository.save(empleado);
    }

    // Actualizar un empleado existente
    public Empleado actualizar(Long id, Empleado datos) {
        Empleado existente = empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));
        existente.setNombre(datos.getNombre());
        existente.setDepartamento(datos.getDepartamento());
        existente.setSalario(datos.getSalario());
        return empleadoRepository.save(existente);
    }

    // Eliminar un empleado
    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }
}
