/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciondeeditorial;

import java.util.ArrayList;

/**
 *
 * @author Aprendiz
 */
public class Editorial {
    private String nombre;
    private String direccion;
    private ArrayList<Autor>autoresRegistrados;

    public Editorial(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }
public void autoresRegistrados(Autor autoresRegistrados){
    this.autoresRegistrados.add(autoresRegistrados);
    
}

    public ArrayList<Autor> getAutoresRegistrados() {
        return autoresRegistrados;
    }

    public void setAutoresRegistrados(ArrayList<Autor> autoresRegistrados) {
        this.autoresRegistrados = autoresRegistrados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
}
