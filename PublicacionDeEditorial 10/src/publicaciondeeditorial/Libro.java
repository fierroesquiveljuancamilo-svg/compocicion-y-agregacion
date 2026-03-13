/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package publicaciondeeditorial;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author Aprendiz
 */
public class Libro {
    private String titulo;
    private LocalDateTime fechaDePublicacion;
    private ArrayList<Capitulo>capitulos;

    public Libro(String titulo, LocalDateTime fechaDePublicacion) {
        this.titulo = titulo;
        this.fechaDePublicacion = fechaDePublicacion;
    }
    public void capitulos(String titulo, int numeroDePaginas) {
        Capitulo capitulos = new Capitulo(titulo,numeroDePaginas);
        this.capitulos.add(capitulos);
        
    }

    public ArrayList<Capitulo> getCapitulos() {
        return capitulos;
    }

    public void setCapitulos(ArrayList<Capitulo> capitulos) {
        this.capitulos = capitulos;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDateTime getFechaDePublicacion() {
        return fechaDePublicacion;
    }

    public void setFechaDePublicacion(LocalDateTime fechaDePublicacion) {
        this.fechaDePublicacion = fechaDePublicacion;
    }
    
    
}
