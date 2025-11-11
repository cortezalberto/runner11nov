package oo.pkg4;

public class Casa extends Edificio{
    
    private boolean plantaalta;
    private int superficie;

    public Casa() {
    }

    
    
    public Casa(boolean plantaalta, int superficie) {
        this.plantaalta = plantaalta;
        this.superficie = superficie;
    }

      

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }


    public boolean isPlantaalta() {
        return plantaalta;
    }

    public void setPlantaalta(boolean plantaalta) {
        this.plantaalta = plantaalta;
    }


    public float valuar() {
        float resultado =avaluopormetro*superficie;
        float resultadoverdadero =resultado*3.20f;
        
        System.out.println("Ejecuto el valuar de casa");
        return resultadoverdadero;
    }

}
