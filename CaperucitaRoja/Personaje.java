public class Personaje extends Escenario {
    private String nombre;
    private String rol;
    private String id;

    public String getNombre() { 
        return nombre; 
    }
    public String getRol() { 
        return rol; 
    }
    public String getId() { 
        return id; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public void setRol(String rol) { 
        this.rol = rol; 
    }
    public void setId(String id) { 
        this.id = id; 
    }
}