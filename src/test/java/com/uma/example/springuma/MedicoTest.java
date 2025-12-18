package com.uma.example.springuma;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.uma.example.springuma.model.Medico;

public class MedicoTest {

    private Medico medico;

    @BeforeEach
    public void setUp() {
        medico = new Medico();
    }

    @Test
    @DisplayName("Comprobamos que el id se obtienen correctamente")
    public void id_getId_Correcto() {
        // Arrange
        int id = 1;
        medico.setId(id);

        // Act
        int id_obtenido = medico.getId();

        // Assert
        assertEquals(id, id_obtenido);
    }

    @Test
    @DisplayName("Comprobamos que el médico se crea correctamente con número de colegiado")
    public void medico_Constructor_Correcto() {
        // Arrange
        String numColegiado = "COL123";

        // Act
        Medico medico = new Medico();
        medico.setNumColegiado(numColegiado);
        String num_obtenido = medico.getNumColegiado();

        // Assert
        assertEquals(numColegiado, num_obtenido);
    }

    @Test
    @DisplayName("Comprobamos que el nombre se obtiene correctamente")
    public void nombre_getNombre_Correcto() {
        // Arrange
        String nombre = "Lydia";
        medico.setNombre(nombre);

        // Act
        String nombre_obtenido = medico.getNombre();

        // Assert
        assertEquals(nombre, nombre_obtenido);
    }

    @Test
    @DisplayName("Comprobamos que los apellidos se obtienen correctamente")
    public void apellidos_getApellidos_Correcto() {
        // Arrange
        String apellidos = "Alba Rojano";
        medico.setApellidos(apellidos);

        // Act
        String apellidos_obtenidos = medico.getApellidos();

        // Assert
        assertEquals(apellidos, apellidos_obtenidos);
    }

    @Test
    @DisplayName("Comprobamos que el teléfono se obtiene correctamente")
    public void telefono_getTelefono_Correcto() {
        // Arrange
        String telefono = "600123456";
        medico.setTelefono(telefono);

        // Act
        String telefono_obtenido = medico.getTelefono();

        // Assert
        assertEquals(telefono, telefono_obtenido);
    }

    @Test
    @DisplayName("Comprobamos que la contraseña se obtiene correctamente")
    public void contrasenya_getContrasenya_Correcto() {
        // Arrange
        String contrasenya = "password123";
        medico.setContrasenya(contrasenya);

        // Act
        String contrasenya_obtenida = medico.getContrasenya();

        // Assert
        assertEquals(contrasenya, contrasenya_obtenida);
    }

    @Test
    @DisplayName("Comprobamos que la especialidad se obtiene correctamente")
    public void especialidad_getEspecialidad_Correcto() {
        // Arrange
        String especialidad = "Neurología";
        medico.setEspecialidad(especialidad);

        // Act
        String especialidad_obtenida = medico.getEspecialidad();

        // Assert
        assertEquals(especialidad, especialidad_obtenida);
    }

    @Test
    @DisplayName("Comprobamos que la firma electrónica se obtiene correctamente")
    public void firmaElectronica_getFirmaElectronica_Correcto() {
        // Arrange
        String firma = "firma123";
        medico.setFirmaElectronica(firma);

        // Act
        String firma_obtenida = medico.getFirmaElectronica();

        // Assert
        assertEquals(firma, firma_obtenida);
    }
}
