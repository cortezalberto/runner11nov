package oo.pkg4;


public abstract class Edificio {
    
    protected final float avaluopormetro = 12.8f;
    protected Lote seConstruye;

    public Edificio() {
    } 
    
    public float getAvaluopormetro() {
        return avaluopormetro;
    }

    public Lote getSeConstruye() {
        return seConstruye;
    }

    public void setSeConstruye(Lote seConstruye) {
        this.seConstruye = seConstruye;
    }      
    public abstract float valuar();
}
