package oo.pkg3;


public abstract class Edificio {
    
    protected final float avaluopormetro = 12.8f;

    public Edificio() {
        System.out.println("Constructor de clase abstracta");
    } 
    
    public float getAvaluopormetro() {
        return avaluopormetro;
    }

    public abstract float valuar();
}
