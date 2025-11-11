package oo;


public class OO2 {

    public static void main(String[] args) {
      Escritura esc1 = new Escritura(1, 400, "San Juan 77");
      Escritura esc2 = new Escritura(2, 573, "Rodriguez 273");
      
      esc1.Mostrar(esc1);
      esc2.Mostrar(esc2);
        System.out.println("------------------------------------");
        
      loteEscritura le1 = new loteEscritura(1, "Sarmiento 54", 100, 400);
      loteEscritura le2 = new loteEscritura(2, "Pedro Molina 35", 200, 312);
      
      le1.mostrar(le1);
      le1.mostrar(le2);
    }
    
}
