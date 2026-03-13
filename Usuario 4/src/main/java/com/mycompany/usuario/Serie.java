/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.usuario;
import java.util.ArrayList;
/**
 *
 * @author Aprendiz
 */
public class Serie {
    private String titulo;
    private String genero;
    private String temporada;
    private ArrayList<Temporada>contieneTemporadas;

    public Serie(String titulo, String genero, String temporada) {
        this.titulo = titulo;
        this.genero = genero;
        this.temporada = temporada;
    }

    public void contieneTemporadas(Temporada contieneTemporadas) {
        this.contieneTemporadas.add(contieneTemporadas);
        
    }

    public ArrayList<Temporada> getContieneTemporadas() {
        return contieneTemporadas;
    }

    public void setContieneTemporadas(ArrayList<Temporada> contieneTemporadas) {
        this.contieneTemporadas = contieneTemporadas;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }
    
    
}
