package oo.pkg5;

public class Inscripcion {
    
    private Curso paraEl;
    private Estudiante alumno;
    
    
    
    public Estudiante getAlumno(){
        return alumno;
    }
    public void setAlumno (Estudiante alumno) {
        this.alumno = alumno;
    }

    public Curso getParaEl() {
        return paraEl;
    }

    public void setParaEl(Curso paraEl) {
        this.paraEl = paraEl;
    }

    public Inscripcion(Curso paraEl, Estudiante alumno) {
        this.paraEl = paraEl;
        this.alumno = alumno;
    }
    
    public Inscripcion() {
    }
    
}
