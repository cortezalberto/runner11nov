/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package oo.pkg6;

import Componentes.*;
import Vehiculos.*;

/**
 *
 * @author Pablo
 */
public class Fabrica {
    public final String nombre;

    public Fabrica(String nombre) {
        this.nombre = nombre;
    }
    
    public Producto crea(Chasis c, Fabrica f){
    Auto auto = new Auto(this);
    auto.setChasis(c);
    return auto;
    }
    
    public Producto crea(Fabrica f, Chasis c){
    Camion camion = new Camion(this);
    camion.setChasis(c);
    return camion;
    }
}
