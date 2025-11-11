
package oo.pkg4;

public class Escritura {
    
    private Integer numero;
    private String titular;
    
    private Registro refRegistro;
    private Lote refLote;

    
    public Escritura() {
    }

    public Escritura(Integer numero, String titular) {
        this.numero = numero;
        this.titular = titular;
    }
  
    
    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public Integer getNumero() {
        return numero;
    }
    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Registro getRefRegistro() {
        return refRegistro;
    }

    public void setRefRegistro(Registro refRegistro) {
        this.refRegistro = refRegistro;
    }

    public Lote getRefLote() {
        return refLote;
    }

    public void setRefLote(Lote refLote) {
        this.refLote = refLote;
    }
    
    

}
