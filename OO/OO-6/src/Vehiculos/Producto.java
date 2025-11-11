/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vehiculos;
import Componentes.*;
import java.util.ArrayList;
import java.util.List;
import oo.pkg6.*;
/**
 *
 * @author Pablo
 */
public abstract class Producto implements Vehiculo{
    protected float precio;
    public final Fabrica construidoPor;
    protected Chasis compuesto;
    protected Motor impulsado;
    protected List<Rueda> usa = new ArrayList();

    public Producto(Fabrica construidoPor) {
        this.construidoPor = construidoPor;
    }

    public Producto(float precio, Fabrica construidoPor, Chasis compuesto) {
        this.precio = precio;
        this.construidoPor = construidoPor;
        this.compuesto = compuesto;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public Chasis getChasis() {
        return compuesto;
    }

    public void setChasis(Chasis compuesto) {
        this.compuesto = compuesto;
        compuesto.setPertenece(this);
    }

    public Motor getMotor() {
        return impulsado;
    }

    public void ponerMotor(Motor impulsado) {
        this.impulsado = impulsado;
        impulsado.setInstalado(this);
    }

    public List<Rueda> getRuedas() {
        return usa;
    }

    public void setUsa(List<Rueda> usa) {
        this.usa = usa;
    }

    public void ponerRueda(Rueda rueda){
    this.usa.add(rueda);
    }
    
    
    
    public void verDatos(){
        System.out.println("El precio es: "+this.getPrecio());
        System.out.println("El numero de motor es: "+this.getMotor().getNumero());
        System.out.println("El numero de chasis es: "+this.getChasis().getNumero());
        System.out.println("La marca de ruedas que usa es: "+this.getRuedas().get(1).getMarca());
    }
}
