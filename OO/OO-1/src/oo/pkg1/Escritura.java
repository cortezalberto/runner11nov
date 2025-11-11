package oo.pkg1;

/**
 *
 * @author Pablo
 */
public class Escritura {

    public final Integer numero;
    public final int superficie;
    private String Domicilio;

    public Escritura(Integer numero, int superficie) {
        this.numero = numero;
        this.superficie = superficie;
    }

    public Escritura(Integer numero, int superficie, String Domicilio) {
        this.numero = numero;
        this.superficie = superficie;
        this.Domicilio = Domicilio;
    }
    
    public Escritura (Escritura e){
    this.numero = e.numero;
    this.superficie = e.superficie;
    this.Domicilio = e.getDomicilio();
    }

    public String getDomicilio() {
        return Domicilio;
    }

    public void setDomicilio(String Domicilio) {
        this.Domicilio = Domicilio;
    }
    
    public void mostrar(){
        System.out.println("Escritura numero: "+this.numero);
        System.out.println("Superficie registrada: "+this.superficie);
        System.out.println("Domicilio registrado: "+this.getDomicilio());
        System.out.println("_____________________________");
    }
}
