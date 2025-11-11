package oo.pkg4;


public class Lote {
    
    public final Integer idPadron;    
    private String Domicilio;
    private float avaluopormetro;
    public final float superficie;
    public Registro inscripto;    
    private Escritura pertenece;
    private Edificio construcicon;


    public Lote(Integer idPadron, float superficie) {
        this.idPadron = idPadron;
        this.superficie = superficie;
    }

    public Lote(Integer idPadron, String Domicilio, float avaluopormetro, float superficie) {
        this.idPadron = idPadron;
        this.Domicilio = Domicilio;
        this.avaluopormetro = avaluopormetro;
        this.superficie = superficie;
    }

    
    public float getSuperficie() {
        return superficie;
    }
    public float getAvaluopormetro() {
        return avaluopormetro;
    }
    public void setAvaluopormetro(float avaluopormetro) {
        this.avaluopormetro = avaluopormetro;
    }
    public String getDomicilio() {
        return Domicilio;
    }
    public void setDomicilio(String Domicilio) {
        this.Domicilio = Domicilio;
    }
    public Integer getIdPadron() {
        return idPadron;
    }
    public Registro getInscripto() {
        return inscripto;
    }

    public void setInscripto(Registro inscripto) {
        this.inscripto = inscripto;
    }
    
     public Escritura getPertenece() {
        return pertenece;
    }

    public void setPertenece(Escritura pertenece) {
        this.pertenece = pertenece;
    }
    
    public Edificio getConstrucicon() {
        return construcicon;
    }

    public void setConstrucicon(Edificio construcicon) {
        this.construcicon = construcicon;
    }
    
    public float valuar (){
        float resultado = avaluopormetro*superficie;
        float resultadoverdadero = resultado*1.20f;
        return resultadoverdadero; 
    }
}
