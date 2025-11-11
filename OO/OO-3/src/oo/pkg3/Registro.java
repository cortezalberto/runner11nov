package oo.pkg3;

import java.util.ArrayList;


public class Registro {
    
    public static float coefAvaluoEdificio=17.5f;
    public String municipio;
    private float tasa;
    public ArrayList inmueble = new ArrayList();

    public Registro() {
    }

    public Registro(String municipio, float tasa) {
        this.municipio = municipio;
        this.tasa = tasa;
    }
    
    
    public float getTasa() {
        return tasa;
    }

    public void setTasa(float tasa) {
        this.tasa = tasa;
    }


    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public float getCoefAvaluoEdificio() {
        return coefAvaluoEdificio;
    }

    public void setCoefAvaluoEdificio(float coefAvaluoEdificio) {
        this.coefAvaluoEdificio = coefAvaluoEdificio;
    }

    public ArrayList getInmueble() {
        return inmueble;
    }

    public void setInmueble(ArrayList inmueble) {
        this.inmueble = inmueble;
    }

    public void agregarInmueblres(Lote lot){
        inmueble.add(lot);     
    }
    
    public void EmitirBoletos(){
        recorrerInmueble();
        
    }
    
    public void recorrerInmueble(){
        for (Object iterador : inmueble){
            System.out.println("ID del lote: "+((Lote)iterador).idPadron);
            System.out.println("Domicilio del lote: "+((Lote)iterador).getDomicilio());
            System.out.println("Avaluo por metro del lote: "+((Lote)iterador).getAvaluopormetro());
            System.out.println("Superficie del lote: "+((Lote)iterador).superficie);
            System.out.println("Registrado en el municipio: "+((Lote)iterador).inscripto.getMunicipio());
            System.out.println("____________________________");
        }
    }
    
    public void registrar(Lote lo, String titular, Integer numero){
    this.agregarInmueblres(lo);
    lo.setInscripto(this);
    Escritura esc = new Escritura (titular, this, lo, numero);
    
    }
    public void valuar(Lote lo){
        System.out.println("El lote con padron: "+lo.idPadron+" esta valuado en"+lo.valuar());
    
    }
    
 

}
