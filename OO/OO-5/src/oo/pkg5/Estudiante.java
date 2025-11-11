package oo.pkg5;

import java.util.ArrayList;

public class Estudiante extends Persona {
    
    private Integer legajo;
    private ArrayList<Inscripcion> inscripto = new ArrayList ();

    public Estudiante() {
    }
    
    public void setArrayList (ArrayList<Inscripcion> inscripto){
        this.inscripto = inscripto;
    }
    public ArrayList<Inscripcion> getInscripto() {
    return inscripto; 
}

    public Estudiante(Integer legajo, String nombre) {
        super(nombre);
        this.legajo = legajo;
    }
    
    

    public Integer getLegajo() {
        return legajo;
    }

    public void setLegajo(Integer legajo) {
        this.legajo = legajo;
    }
    
    public void AgregarInscripcion (Inscripcion insc){
        inscripto.add(insc);        
    }
    
   public void RecorrerInscripcion (){
       for (Inscripcion i : inscripto) {
           
       }
   }
   
   
       
    
       
       
       
        
        

                }
