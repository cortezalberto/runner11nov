package oo.pkg4;

import java.util.ArrayList;


public class Ph extends Edificio{
    
    public byte cantPisos;
    private ArrayList <Departamento> unidad= new ArrayList();

    public Ph() {
    }

    public Ph(byte cantPisos) {
        this.cantPisos = cantPisos;
    }
    
    

    public byte getCantPisos() {
        return cantPisos;
    }

    public void setCantPisos(byte cantPisos) {
        this.cantPisos = cantPisos;
    }

    public ArrayList<Departamento> getUnidad() {
        return unidad;
    }

   
    
    public float valuar() {
        float subtotal = 0;
        for (Departamento n : unidad){
        float resultado = avaluopormetro * n.getSuperficie();
        float resultadoverdadero = (resultado * 1.20f);
        System.out.println("Piso: "+ n.getPiso()+" Dpto: "+n.getDto()+"= $"+resultadoverdadero);
        subtotal = subtotal+resultadoverdadero;
        }
        System.out.println("Ejecuto el valuar de ph");
        return subtotal;
    }
    
    public void agregarDepartamento (Departamento dep){
        unidad.add(dep);
    }
    
    public void setUnidad(ArrayList<Departamento> unidad) {
        this.unidad = unidad;
    }
}
