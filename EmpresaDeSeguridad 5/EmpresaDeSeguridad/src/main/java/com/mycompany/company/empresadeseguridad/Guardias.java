/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.empresadeseguridad;

/**
 *
 * @author Usuario
 */
public class Guardias {
    private String nombre;
    private String apellido;
    private String DocumentoIdentidad;
    private String numeroTelefonico;

    public Guardias(String nombre, String apellido, String DocumentoIdentidad, String numeroTelefonico) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.DocumentoIdentidad = DocumentoIdentidad;
        this.numeroTelefonico = numeroTelefonico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumentoIdentidad() {
        return DocumentoIdentidad;
    }

    public void setDocumentoIdentidad(String DocumentoIdentidad) {
        this.DocumentoIdentidad = DocumentoIdentidad;
    }

    public String getNumeroTelefonico() {
        return numeroTelefonico;
    }

    public void setNumeroTelefonico(String numeroTelefonico) {
        this.numeroTelefonico = numeroTelefonico;
    }
    
    
    
    
}
