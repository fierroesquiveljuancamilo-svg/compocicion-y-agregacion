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
public class Temporada {
   private int numeroTemporada; 
   private int episodios;
   private ArrayList<Episodios>contieneEpisodios;

    public Temporada(int numeroTemporada, int episodios) {
        this.numeroTemporada = numeroTemporada;
        this.episodios = episodios;
    }

    public void contieneEpisodios(String titulo, double duracionMinutos) {
    Episodios contieneEpisodios = new Episodios(titulo, duracionMinutos);
        this.contieneEpisodios.add(contieneEpisodios);
}
    
    public ArrayList<Episodios> getContieneEpisodios() {
        return contieneEpisodios;
    }

    public void setContieneEpisodios(ArrayList<Episodios> contieneEpisodios) {
        this.contieneEpisodios = contieneEpisodios;
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }
   
   
}
