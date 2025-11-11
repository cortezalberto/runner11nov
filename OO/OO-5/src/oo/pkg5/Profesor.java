package oo.pkg5;


public class Profesor extends Persona {

    private Curso Docente;

    public Curso getDocente() {
        return Docente;
    }

    public void setDocente(Curso ocente) {
        this.Docente = Docente;
    }
    

    public Profesor() {
    }

    public Profesor(String nombre) {
        super(nombre);
    }

    public void dicta(Curso c){
        this.setDocente(c);
    }
   
    
}
