package com.uma.example.springuma.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // para ignorar el serializador al devolver un objeto cuenta
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private boolean logueado = false;
    public long getId() {
        return id;
    }
    public Medico (){
        
    }

    //ID

    @Column(unique=true)
    private String dni;
    public String getDni() {
        return dni;
    }
    public void setId(long id) {
        this.id = id;
    }
    //Nombre 
    private String nombre;
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    //Contraseña
    private String contraseña;
    public String getContraseña() {
        return contraseña;
    }
    public void setContraseña(String contraseña) {
        this.contraseña= contraseña;
    }
    //Apellido

    private String apellido;
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    //Telefono
    private int telefono;
    public int getTelefono() {
        return telefono;
    }
    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    private int numColegiado;
    public int getnumColegiado() {
        return numColegiado;
    }
    public void setnumColegiado(int numColegiado) {
        this.numColegiado= numColegiado;
    }

    private String especialidad;
    public String especialidad() {
        return especialidad;
    }
    public void setEspecialidad(String especialidad) {
        this.especialidad= especialidad;
    }
    private String firma;
    public String firma() {
        return firma;
    }
    public void setFirma(String firma) {
        this.firma= firma;
    }

    public boolean login(String dni, String contraseña) {
        return this.dni.equals(dni) && this.contraseña.equals(contraseña);
    }

    public boolean logout() {
    if (this.logueado) {
        this.logueado = false;
        return true;
    }
    return false; 
}

public boolean isLogueado() {
    return logueado;
}
    

    

}
