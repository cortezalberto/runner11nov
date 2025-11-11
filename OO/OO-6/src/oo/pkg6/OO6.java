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
public class OO6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Fabrica f1 = new Fabrica("Ford");
       
       Auto a1 = null;
       a1 = (Auto)f1.crea(new Chasis("A123"), f1); // Se crea el auto con la composicion
       Rueda r1= new Rueda("Pireli"); //Se crean todas las ruedas
       Rueda r2= new Rueda("Pireli");
       Rueda r3= new Rueda("Pireli");
       Rueda r4= new Rueda("Pireli");
       Motor m1 = new Motor("1"); // Se crea el motor para el auto
       // Se ensambla el auto
       a1.ponerMotor(m1);
       
       a1.ponerRueda(r1);
       a1.ponerRueda(r2);
       a1.ponerRueda(r3);
       a1.ponerRueda(r4);
       
       a1.setPrecio(100000f);
       
       a1.verDatos();
       
       
       Fabrica f2 = new Fabrica("Mercedes");
       Camion c1 = (Camion)f2.crea(f2,new Chasis("B456"));
       
       Rueda r5 = new Rueda("Dunlop");
       Rueda r6 = new Rueda("Dunlop");
       Rueda r7 = new Rueda("Dunlop");
       Rueda r8 = new Rueda("Dunlop");
       Rueda r9 = new Rueda("Dunlop");
       Rueda r10 = new Rueda("Dunlop");
       Rueda r11 = new Rueda("Dunlop");
       Rueda r12 = new Rueda("Dunlop");
       
       Motor m2 = new Motor("3j");
       
       c1.setCapCarga(50);
       
       c1.ponerMotor(m2);
       c1.ponerRueda(r5);
       c1.ponerRueda(r6);
       c1.ponerRueda(r7);
       c1.ponerRueda(r8);
       c1.ponerRueda(r9);
       c1.ponerRueda(r10);
       c1.ponerRueda(r11);
       c1.ponerRueda(r12);
       
       c1.setPrecio(2000000f);
       
       c1.verDatos();
    }
    
}
