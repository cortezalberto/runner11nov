package oo.pkg1;

/**
 *
 * @author Pablo
 */
public class OO1 {

    public static void main(String[] args) {
        Escritura objeto1 = new Escritura(new Integer(1), 350);
        objeto1.setDomicilio("San Martin 600");
        objeto1.mostrar();
        
        Escritura objeto2 = new Escritura(new Integer(2), 450, "Rodriguez 273");
        objeto2.mostrar();
    }
    
}
