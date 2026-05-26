package empleados.controller;

import empleados.model.Empleado;
import empleados.repository.EmpleadoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmpleadoControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @BeforeEach
    void setup() {
        empleadoRepository.deleteAll();
    }

    @Test
    void testFlujoCompletoCrearYConsultar() {
        // 1. Alta de un registro (Crear)
        Empleado nuevo = new Empleado("Carlos", "Sistemas", 2500.0);
        ResponseEntity<Empleado> responsePost = restTemplate.postForEntity("/empleados", nuevo, Empleado.class);
        
        assertEquals(HttpStatus.OK, responsePost.getStatusCode());
        assertNotNull(responsePost.getBody().getId());
        assertEquals("Carlos", responsePost.getBody().getNombre());

        // 2. Consulta (Obtener por ID)
        Long id = responsePost.getBody().getId();
        ResponseEntity<Empleado> responseGet = restTemplate.getForEntity("/empleados/" + id, Empleado.class);
        
        assertEquals(HttpStatus.OK, responseGet.getStatusCode());
        assertEquals("Sistemas", responseGet.getBody().getDepartamento());
    }
}
