public class Cesta {
    private String tamanio;
    private String color;
    private String material;
    private double peso;
    private Elementos elemento;

    public String getTamanio() { 
        return tamanio; 
    }
    public String getColor() { 
        return color; 
    }
    public String getMaterial() { 
        return material; 
    }
    public double getPeso() { 
        return peso; 
    }
    public Elementos getElemento() { 
        return elemento; 
    }

    public void setTamanio(String tamanio) { 
        this.tamanio = tamanio; 
    }
    public void setColor(String color) { 
        this.color = color; 
    }
    public void setMaterial(String material) { 
        this.material = material; 
    }
    public void setPeso(double peso) { 
        this.peso = peso; 
    }
    public void setElemento(Elementos elemento) { 
        this.elemento = elemento; 
    }

    public void verificarEstado() {System.out.println("Tamaño: " + tamanio + ", Color: " + color +", Material: " + material + ", Peso: " + peso);
    }
}