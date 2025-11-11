
package oo.pkg5;

import java.util.ArrayList;

class Curso {
    
    private String titulo;
    private ArrayList <Inscripcion> delAlumno = new ArrayList();  

    public Curso() {
    }

    public Curso(String titulo) {
        this.titulo = titulo;
    }

    public ArrayList<Inscripcion> getDelAlumno() {
        return delAlumno;
    }

    public void setDelAlumno(ArrayList<Inscripcion> delAlumno) {
        this.delAlumno = delAlumno;
    }  

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public void AgregarAlumno (Inscripcion insc){
        delAlumno.add(insc);
    }
    
    public void Inscriptos(){
        System.out.println("Los alumnos inscriptos al curso "+this.titulo+" son:");
        for (int i=0; i<delAlumno.size();i++){
            System.out.println("-"+this.getDelAlumno().get(i).getAlumno().getNombre());
        }
    }

}
