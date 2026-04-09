public class Elementos {
    private String nombre;
    private Tipo tipo;
    private double peso;
    private int cantidad;

    public String getNombre() { 
        return nombre; 
    }
    public Tipo getTipo() { 
        return tipo; 
    }
    public double getPeso() { 
        return peso; 
    }
    public int getCantidad() { 
        return cantidad; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public void setTipo(Tipo tipo) { 
        this.tipo = tipo; 
    }
    public void setPeso(double peso) { 
        this.peso = peso; 
    }
    public void setCantidad(int cantidad) { 
        this.cantidad = cantidad; 
    }

    public double sumasPeso() {
        return peso * cantidad;
    }
}