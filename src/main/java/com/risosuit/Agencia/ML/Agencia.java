/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.risosuit.Agencia.ML;

import java.util.ArrayList;

/**
 *
 * @author ALIEN62
 */
public class Agencia {
    private int IdAgencia;
    private String Nombre;
    private String NombreEncargado;
    private String Correo;
    private String Telefono;
    private String Celuar;
    public ArrayList<Vehiculo> Vehiculos;

    public ArrayList<Vehiculo> getVehiculos() {
        return Vehiculos;
    }

    public void setVehiculos(ArrayList<Vehiculo> Vehiculos) {
        this.Vehiculos = Vehiculos;
    }

   
    

    public int getIdAgencia() {
        return IdAgencia;
    }

    public void setIdAgencia(int IdAgencia) {
        this.IdAgencia = IdAgencia;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getNombreEncargado() {
        return NombreEncargado;
    }

    public void setNombreEncargado(String NombreEncargado) {
        this.NombreEncargado = NombreEncargado;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getCeluar() {
        return Celuar;
    }

    public void setCeluar(String Celuar) {
        this.Celuar = Celuar;
    }
    
    
    
    
    
}
