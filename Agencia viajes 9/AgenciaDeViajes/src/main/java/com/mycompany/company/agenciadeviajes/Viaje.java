/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.company.agenciadeviajes;
import java.time.LocalDateTime;
import java.util.ArrayList;
/**
 *
 * @author Usuario
 */
public class Viaje {
    private String destino;
    private LocalDateTime fecha;
    private long Costo;
    private ArrayList<ReservarHoteles>reservarhoteles;
    private ArrayList<Actividades>actividades;
    

    public Viaje(String destino, LocalDateTime fecha, long Costo) {
        this.destino = destino;
        this.fecha = fecha;
        this.Costo = Costo;
    }

    public void TraerReservarHoteles(LocalDateTime fechaReserva, LocalDateTime fechaEntrada, LocalDateTime fechaSalida, String cantidadPersonas){
      ReservarHoteles reservarhoteles = new ReservarHoteles(fechaReserva,fechaEntrada,fechaSalida,cantidadPersonas);
        this.reservarhoteles.add(reservarhoteles);
    }
    
    public void Traeractividades(String nombre, String descripcion, LocalDateTime duracion){
    Actividades actividades = new Actividades(nombre,descripcion,duracion);
    this.actividades.add(actividades);
    }
    
    public void Traer 
   
    
    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public long getCosto() {
        return Costo;
    }

    public void setCosto(long Costo) {
        this.Costo = Costo;
    }
    
    
    
    
}
