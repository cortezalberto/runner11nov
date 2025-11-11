package oo.pkg3;

/**
 *
 * @author Pablo
 */
public class OO3 {

    public static void main(String[] args) {
        Registro r1=new Registro("Ciudad", 2.5f);
        Lote lote1 = new Lote(1234, "Rodriguez 273", 3000, 350);
        
        r1.registrar(lote1,"Pablo moron",1); // El metodo registrar establece todas las relaciones, asigna objetos a los punteros
        
        r1.EmitirBoletos();
        r1.valuar(lote1);
    }
    
}
