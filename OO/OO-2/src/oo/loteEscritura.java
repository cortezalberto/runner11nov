package oo;

public class loteEscritura {
    
    public Integer idPadron;
    private String domicilio;
    private float avaluoxmt;
    public int superficie;

    public int getSuperficie() {
        return superficie;
    }
    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }
    public float getAvaluoxmt() {
        return avaluoxmt;
    }
    public void setAvaluoxmt(float avaluoxmt) {
        this.avaluoxmt = avaluoxmt;
    }
    public String getDomicilio() {
        return domicilio;
    }
    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }
    public Integer getIdPadron() {
        return idPadron;
    }
    public void setIdPadron(Integer idPadron) {
        this.idPadron = idPadron;
    }

    public loteEscritura() {
    }

    public loteEscritura(Integer idPadron, String domicilio, float acaluoxmt, int superficie) {
        this.idPadron = idPadron;
        this.domicilio = domicilio;
        this.avaluoxmt = acaluoxmt;
        this.superficie = superficie;
    }
    
    private float producto (loteEscritura le){
        float pro=le.getAvaluoxmt()*le.getSuperficie();
        return pro;
    }

    public float valuar (loteEscritura le){
        float valuar = le.producto(le);
        return valuar;
    }
    
    public void mostrar (loteEscritura le){
        System.out.println("ID del lote: "+ le.getIdPadron());
        System.out.println("-Domicilio: "+le.getDomicilio());
        System.out.println("-Avaluo por metro: $"+le.getAvaluoxmt());
        System.out.println("-Superficie: "+ le.getSuperficie());
        System.out.println("-Valuado en: $"+valuar(le));
    }
}
