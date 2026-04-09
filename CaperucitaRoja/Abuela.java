public class Abuela extends Personaje {
    private int edad;
    private boolean salud;
    private boolean rescatada;

    public int getEdad() { 
        return edad; 
    }
    public boolean isSalud() { 
        return salud; 
    }
    public boolean isRescatada() { 
        return rescatada; 
    }

    public void setEdad(int edad) { 
        this.edad = edad; 
    }
    public void setSalud(boolean salud) { 
        this.salud = salud; 
    }
    public void setRescatada(boolean rescatada) { 
        this.rescatada = rescatada; 
    }
}