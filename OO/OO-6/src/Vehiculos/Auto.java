/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vehiculos;

import Componentes.Chasis;
import Componentes.Motor;
import Componentes.Rueda;
import oo.pkg6.Fabrica;

/**
 *
 * @author Pablo
 */
public class Auto extends Producto{

    public Auto(Fabrica construidoPor) {
        super(construidoPor);
    }

public void verDatos(){
System.out.println("El fabricante del auto es: "+this.construidoPor.nombre);
super.verDatos();
    System.out.println("_________________________");
}

  
    
}
