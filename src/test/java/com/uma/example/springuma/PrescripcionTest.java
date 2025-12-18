package com.uma.example.springuma;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.uma.example.springuma.model.Prescripcion;

public class PrescripcionTest {

    private Prescripcion prescripcion;

    @BeforeEach
    public void setUp() {
        prescripcion = new Prescripcion();
    }

    @Test
    @DisplayName("Comprobamos que el nombre se obtiene correctamente")
    public void nombre_getNombre_Correcto() {
        // Arrange
        String nombre = "Ibuprofeno";
        prescripcion.setNombre(nombre);

        // Act
        String nombre_obtenido = prescripcion.getNombre();

        // Assert
        assertEquals(nombre, nombre_obtenido);
    }

    @Test
    @DisplayName("Comprobamos que la fecha de inicio se obtiene correctamente")
    public void fechaInicio_getFechaInicio_Correcto() {
        // Arrange
        LocalDate fechaInicio = LocalDate.of(2025, 12, 17);
        prescripcion.setFechaInicio(fechaInicio);

        // Act
        LocalDate fechaInicio_obtenida = prescripcion.getFechaInicio();

        // Assert
        assertEquals(fechaInicio, fechaInicio_obtenida);
    }

    @Test
    @DisplayName("Comprobamos que la fecha de fin se obtiene correctamente")
    public void fechaFin_getFechaFin_Correcto() {
        // Arrange
        LocalDate fechaFin = LocalDate.of(2025, 12, 31);
        prescripcion.setFechaFin(fechaFin);

        // Act
        LocalDate fechaFin_obtenida = prescripcion.getFechaFin();

        // Assert
        assertEquals(fechaFin, fechaFin_obtenida);
    }

    @Test
    @DisplayName("Comprobamos que la dosis se obtiene correctamente")
    public void dosis_getDosis_Correcto() {
        // Arrange
        int dosis = 2;
        prescripcion.setDosis(dosis);

        // Act
        int dosis_obtenida = prescripcion.getDosis();

        // Assert
        assertEquals(dosis, dosis_obtenida);
    }

    @Test
    @DisplayName("Comprobamos que la descripción se obtiene correctamente")
    public void descripcion_getDescripcion_Correcto() {
        // Arrange
        String descripcion = "Tomar después de comer";
        prescripcion.setDescripcion(descripcion);

        // Act
        String descripcion_obtenida = prescripcion.getDescripcion();

        // Assert
        assertEquals(descripcion, descripcion_obtenida);
    }

    @Test
    @DisplayName("Comprobamos que el id se obtiene correctamente")
    public void id_getId_Correcto() {
        // Arrange
        int id = 1;
        prescripcion.setId(id);

        // Act
        int id_obtenido = prescripcion.getId();

        // Assert
        assertEquals(id, id_obtenido);
    }
}