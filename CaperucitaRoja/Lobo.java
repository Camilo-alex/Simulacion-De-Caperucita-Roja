public class Lobo extends Personaje {
    private boolean hambre;
    private boolean vivo;

    public boolean isHambre() { 
        return hambre; 
    }
    public boolean isVivo() { 
        return vivo; 
    }

    public void setHambre(boolean hambre) { 
        this.hambre = hambre; 
    }
    public void setVivo(boolean vivo) { 
        this.vivo = vivo; 
    }

    public void hablar() { 
        System.out.println("El lobo habla..."); 
    }
    public void disfrazar() { 
        System.out.println("El lobo se disfraza..."); 
    }
    public void correr() { 
        System.out.println("El lobo corre..."); 
    }
    public void tragar() { 
        System.out.println("El lobo traga..."); 
    }
}