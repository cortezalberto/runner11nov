package oo;


public class Escritura {
    
        public Integer numero;
        public int superficie;       
        private String domicilio;

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

        
        
        
    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

 

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }

    public Escritura() {
    }

    public Escritura(Integer numero, int superficie, String domicilio) {
        this.numero = numero;
        this.superficie = superficie;
        this.domicilio = domicilio;
    }
    
    public void Mostrar (Escritura esc) {
        System.out.println("La escritura nº " + esc.getNumero()+" tiene:");
        System.out.println("*Superficie: "+ esc.getSuperficie());
        System.out.println("*Domicilio: "+ esc.getDomicilio());
}


}


 
