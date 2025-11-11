/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Componentes;

import Vehiculos.Producto;

/**
 *
 * @author Pablo
 */
public class Chasis {
    public final String numero;
    private Producto pertenece; 
    public Chasis(String numero) {
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    public Producto getPertenece() {
        return pertenece;
    }

    public void setPertenece(Producto pertenece) {
        this.pertenece = pertenece;
    }
    
    
}
