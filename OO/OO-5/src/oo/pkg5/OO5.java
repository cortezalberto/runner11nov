/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package oo.pkg5;

/**
 *
 * @author Pablo
 */
public class OO5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Profesor prof1 = new Profesor("Alberto Cortez");
        Estudiante alu1 = new Estudiante(44443, "Moron Pablo");
        Estudiante alu2 = new Estudiante(44444, "Otro estudiante");
        Curso c1 = new Curso("Paradigmas");
        prof1.setDocente(c1);
        Inscripcion insc1 = new Inscripcion(c1, alu1);
        Inscripcion insc2 = new Inscripcion(c1, alu2);
        
        c1.AgregarAlumno(insc1);
        c1.AgregarAlumno(insc2);
        alu1.AgregarInscripcion(insc1);
        alu2.AgregarInscripcion(insc2);
        
        prof1.dicta(c1);
        c1.Inscriptos();
        
    }
    
}
