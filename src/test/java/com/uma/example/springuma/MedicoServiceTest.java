package com.uma.example.springuma;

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
import com.uma.example.springuma.model.repository.MedicoRepository;
import com.uma.example.springuma.model.service.MedicoService;

@ExtendWith(MockitoExtension.class)
public class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    private Medico medico;

    @BeforeEach
    public void setUp() {
        medico = new Medico();
        medico.setId(1);
        medico.setNombre("Juan");
        medico.setApellidos("García");
        medico.setTelefono("600123456");
        medico.setContrasenya("password");
        medico.setNumColegiado("COL1");
        medico.setEspecialidad("Cardiología");
        medico.setFirmaElectronica("firma1");
    }

    @Test
    @DisplayName("Comprobamos que se obtienen todos los médicos")
    public void getAllMedicos_Correcto() {
        // Arrange
        List<Medico> lista = new ArrayList<>();
        lista.add(medico);
        when(medicoRepository.findAll()).thenReturn(lista);

        // Act
        List<Medico> resultado = medicoService.getAllMedicos();

        // Assert
        assertEquals(1, resultado.size());
        verify(medicoRepository).findAll();
    }

    @Test
    @DisplayName("Comprobamos que se obtiene un médico por id correctamente")
    public void getMedico_PorId_Correcto() {
        // Arrange
        when(medicoRepository.getReferenceById(1)).thenReturn(medico);

        // Act
        Medico medico_obtenido = medicoService.getMedico(1);

        // Assert
        assertEquals("Juan", medico_obtenido.getNombre());
        verify(medicoRepository).getReferenceById(1);
    }

    @Test
    @DisplayName("Comprobamos que se añade un médico correctamente")
    public void addMedico_Correcto() {
        // Arrange
        when(medicoRepository.saveAndFlush(medico)).thenReturn(medico);

        // Act
        Medico medico_guardado = medicoService.addMedico(medico);

        // Assert
        assertEquals(medico, medico_guardado);
        verify(medicoRepository).saveAndFlush(medico);
    }

    @Test
    @DisplayName("Comprobamos que se actualiza un médico correctamente")
    public void updateMedico_Correcto() {
        // Arrange
        Medico medicoBD = new Medico();
        medicoBD.setId(1);
        when(medicoRepository.getReferenceById(1)).thenReturn(medicoBD);

        // Act
        medicoService.updateMedico(medico);

        // Assert
        assertEquals("Juan", medicoBD.getNombre());
        assertEquals("García", medicoBD.getApellidos());
        assertEquals("600123456", medicoBD.getTelefono());
        assertEquals("password", medicoBD.getContrasenya());
        assertEquals("COL1", medicoBD.getNumColegiado());
        assertEquals("Cardiología", medicoBD.getEspecialidad());
        assertEquals("firma1", medicoBD.getFirmaElectronica());
        verify(medicoRepository).save(medicoBD);
    }

    @Test
    @DisplayName("Comprobamos que se elimina un médico correctamente")
    public void removeMedico_Correcto() {
        // Arrange

        // Act
        medicoService.removeMedico(medico);

        // Assert
        verify(medicoRepository).delete(medico);
    }

    @Test
    @DisplayName("Comprobamos que se elimina un médico por id correctamente")
    public void removeMedicoID_Correcto() {
        // Arrange
        int id = 1;

        // Act
        medicoService.removeMedicoID(id);

        // Assert
        verify(medicoRepository).deleteById(id);
    }
}

