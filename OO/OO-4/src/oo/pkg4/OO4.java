/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package oo.pkg4;

/**
 *
 * @author Pablo
 */
public class OO4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Registro r1 = new Registro(2.5f, "Ciudad",2.0f);
       Lote lo = new Lote(1, "Rodriguez 273", 5000f, 500);
       Ph ph1 = new Ph((byte) 2);
       Departamento d1 = new Departamento((byte)1, 'A', 200);
       Departamento d2 = new Departamento ((byte)1,'B',200);
       Departamento d3 = new Departamento((byte)2, 'A', 200);
       Departamento d4 = new Departamento ((byte)2, 'B', 200);
       ph1.agregarDepartamento(d1);
       ph1.agregarDepartamento(d2);
       ph1.agregarDepartamento(d3);
       ph1.agregarDepartamento(d4);
       lo.setConstrucicon(ph1);
       Escritura esc1 = new Escritura (1, "Pablo Moron");
       lo.setInscripto(r1);
       esc1.setRefLote(lo);
       esc1.setRefRegistro(r1);
       lo.setInscripto(r1);
       r1.agregarInmueblres(lo);
       r1.EmitirBoletos();
    }
    
}
