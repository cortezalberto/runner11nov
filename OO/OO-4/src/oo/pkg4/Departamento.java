package oo.pkg4;

public class Departamento {
    
    private byte piso;
    private char dto;
    private int superficie;
    

    public Departamento() {
    }

    public Departamento(byte piso, char dto, int superficie) {
        this.piso = piso;
        this.dto = dto;
        this.superficie = superficie;
    }
      

    public int getSuperficie() {
        return superficie;
    }

    public void setSuperficie(int superficie) {
        this.superficie = superficie;
    }


    public char getDto() {
        return dto;
    }

    public void setDto(char dto) {
        this.dto = dto;
    }

    

    public byte getPiso() {
        return piso;
    }

    public void setPiso(byte piso) {
        this.piso = piso;
    }

}
