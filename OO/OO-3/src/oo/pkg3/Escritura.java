package oo.pkg3;

import java.io.*;

public class Escritura implements Serializable {
    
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

    public Escritura(String titular, Registro refRegistro, Lote refLote, Integer numero) {
        this.titular = titular;
        this.refRegistro = refRegistro;
        this.refLote = refLote;
        this.numero=numero;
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
    
    public static void guardarEscritura (Escritura esc) throws IOException {
File f = new File("datos.txt");
FileOutputStream fos = new FileOutputStream(f);
ObjectOutputStream oos = new ObjectOutputStream(fos);
oos.writeObject(esc);
}
    public static Escritura obtenerEscritura () throws IOException, ClassNotFoundException{
        Escritura escritura = null;
        ObjectInputStream ois = null;
        try{
            File f=new File("datos.obj");
            FileInputStream fis=new FileInputStream(f);
            ois=new ObjectInputStream(fis);
            escritura = (Escritura) ois.readObject();
        }catch(IOException io){
            System.out.println("\n******************Fin*****************");
           }finally{
            ois.close();
        }
        return escritura;
    }

}
