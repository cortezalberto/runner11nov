/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vehiculos;

import Componentes.Chasis;
import oo.pkg6.Fabrica;

/**
 *
 * @author Pablo
 */
public class Camion extends Producto{
    private int capCarga;

    public Camion(int capCarga, float precio, Fabrica construidoPor, Chasis compuesto) {
        super(precio, construidoPor, compuesto);
        this.capCarga = capCarga;
    }

    public Camion(int capCarga, Fabrica construidoPor) {
        super(construidoPor);
        this.capCarga = capCarga;
    }

    public Camion(Fabrica construidoPor) {
        super(construidoPor);
    }

     
    public int getCapCarga() {
        return capCarga;
    }

    public void setCapCarga(int capCarga) {
        this.capCarga = capCarga;
    }
    
    public void verDatos(){
     System.out.println("El fabricante del camion es: "+this.construidoPor.nombre);
     System.out.println("La capacidad del camion es: "+this.getCapCarga());
     super.verDatos();
        System.out.println("________________________");
    }
    
}
