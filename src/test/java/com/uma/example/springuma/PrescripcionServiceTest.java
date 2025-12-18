package com.uma.example.springuma;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.uma.example.springuma.model.Medico;
import com.uma.example.springuma.model.Prescripcion;
import com.uma.example.springuma.model.repository.MedicoRepository;
import com.uma.example.springuma.model.repository.PrescripcionRepository;
import com.uma.example.springuma.model.service.PrescripcionService;

@ExtendWith(MockitoExtension.class)
public class PrescripcionServiceTest {

    @Mock
    private PrescripcionRepository prescripcionRepository;

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private PrescripcionService prescripcionService;

    private Prescripcion prescripcion;
    private Medico medico;

    @BeforeEach
    public void setUp() {
        medico = new Medico();
        medico.setId(1);
        medico.setNombre("Juan");

        prescripcion = new Prescripcion();
        prescripcion.setId(1);
        prescripcion.setNombre("Ibuprofeno");
        prescripcion.setDescripcion("Cada 8 horas");
        prescripcion.setDosis(600);
        prescripcion.setFechaInicio(LocalDate.now());
        prescripcion.setFechaFin(LocalDate.now().plusDays(7));
    }

    @Test
    @DisplayName("Comprobamos que se obtienen todas las prescripciones correctamente")
    public void getAllPrescripciones_Correcto() {
        // Arrange
        List<Prescripcion> lista = new ArrayList<>();
        lista.add(prescripcion);
        when(prescripcionRepository.findAll()).thenReturn(lista);

        // Act
        List<Prescripcion> resultado = prescripcionService.getAllPrescripciones();

        // Assert
        assertEquals(1, resultado.size());
        verify(prescripcionRepository).findAll();
    }

    @Test
    @DisplayName("Comprobamos que se obtiene una prescripción por id correctamente")
    public void getPrescripcion_PorId_Correcto() {
        // Arrange
        when(prescripcionRepository.getReferenceById(1)).thenReturn(prescripcion);

        // Act
        Prescripcion prescripcion_obtenida = prescripcionService.getPrescripcion(1);

        // Assert
        assertEquals("Ibuprofeno", prescripcion_obtenida.getNombre());
        verify(prescripcionRepository).getReferenceById(1);
    }

    @Test
    @DisplayName("Comprobamos que se añade una prescripción correctamente asociada a un médico")
    public void addPrescripcion_Correcto() {
        // Arrange
        when(medicoRepository.getReferenceById(1)).thenReturn(medico);
        when(prescripcionRepository.saveAndFlush(prescripcion)).thenReturn(prescripcion);

        // Act
        Prescripcion prescripcion_guardada = prescripcionService.addPrescripcion(1, prescripcion);

        // Assert
        assertEquals(medico, prescripcion_guardada.getMedico());
        verify(medicoRepository).getReferenceById(1);
        verify(prescripcionRepository).saveAndFlush(prescripcion);
    }

    @Test
    @DisplayName("Comprobamos que se actualiza una prescripción correctamente")
    public void updatePrescripcion_Correcto() {
        // Arrange
        Prescripcion prescripcionBD = new Prescripcion();
        prescripcionBD.setId(1);
        when(prescripcionRepository.getReferenceById(1)).thenReturn(prescripcionBD);

        // Act
        prescripcionService.updatePrescripcion(prescripcion);

        // Assert
        assertEquals("Ibuprofeno", prescripcionBD.getNombre());
        assertEquals("Cada 8 horas", prescripcionBD.getDescripcion());
        assertEquals(600, prescripcionBD.getDosis());
        assertEquals(prescripcion.getFechaInicio(), prescripcionBD.getFechaInicio());
        assertEquals(prescripcion.getFechaFin(), prescripcionBD.getFechaFin());
        verify(prescripcionRepository).save(prescripcionBD);
    }

    @Test
    @DisplayName("Comprobamos que se elimina una prescripción correctamente")
    public void removePrescripcion_Correcto() {
        // Arrange

        // Act
        prescripcionService.removePrescripcion(prescripcion);

        // Assert
        verify(prescripcionRepository).delete(prescripcion);
    }

    @Test
    @DisplayName("Comprobamos que se elimina una prescripción por id correctamente")
    public void removePrescripcionID_Correcto() {
        // Arrange
        int id = 1;

        // Act
        prescripcionService.removePrescripcionID(id);

        // Assert
        verify(prescripcionRepository).deleteById(id);
    }
}
