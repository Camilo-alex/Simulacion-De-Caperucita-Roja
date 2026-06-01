package controlador;

import modelo.*;
import java.util.ArrayList;

public class ControladorJuego
{
    private Caperucita caperucita;
    private Abuela     abuela;
    private Lobo       lobo;
    private Lenador    lenador;
    private Bosque     bosque;
    private ArrayList<String> bitacora;

    public ControladorJuego()
    {
        bitacora = new ArrayList<>();
        iniciarHistoria();
    }

    private void iniciarHistoria()
    {
        Arbol arbol = new Arbol("A01", "Pino");
        bosque = new Bosque(100.0, 200.0, arbol);

        caperucita = new Caperucita("P01", "Caperucita Roja", "Protagonista", false);
        abuela     = new Abuela("P02", "Abuela", "Secundario", 75, true, false);
        lobo       = new Lobo("P03", "Lobo Feroz", "Villano", true);
        lenador    = new Lenador("P04", "Leñador", "Secundario");

        registrar("=== Historia iniciada ===");
        registrar("El bosque de " + bosque.getArbol().getTipo()
                + "s aguarda en silencio. El peligro acecha entre los árboles.");
    }


    public String accionLoboHablar()
    {
        if (!lobo.isVivo())
        {
            String msg = "El Lobo Feroz ya no puede hablar: ha sido derrotado.";
            registrar(msg);
            return msg;
        }
        String mensaje = lobo.hablar();
        registrar("El Lobo Feroz abre sus enormes fauces: " + mensaje);
        return mensaje;
    }

    public String accionLoboDisfrazarse()
    {
        if (!lobo.isVivo())
        {
            String msg = "El lobo está muerto y ya no puede disfrazarse.";
            registrar(msg);
            return msg;
        }
        String mensaje = lobo.disfrazarse();
        registrar("Con astucia, " + mensaje
                + " Intenta engañar a Caperucita haciéndose pasar por su abuela.");
        return mensaje;
    }

    public String accionLoboCorrer()
    {
        if (!lobo.isVivo())
        {
            String msg = "El lobo no puede correr, ha sido eliminado de la historia.";
            registrar(msg);
            return msg;
        }
        String mensaje = lobo.correr();
        registrar(mensaje + " Sus zarpas dejan marcas en el suelo del bosque.");
        return mensaje;
    }

    public String accionLoboTragar()
    {
        if (!lobo.isVivo())
        {
            String msg = "El Lobo Feroz ya fue derrotado, no puede realizar ninguna acción.";
            registrar(msg);
            return msg;
        }
        if (!abuela.isSalud())
        {
            String msg = "La abuela ya fue tragada anteriormente por el lobo.";
            registrar(msg);
            return msg;
        }
        String mensajeLobo   = lobo.tragar();
        String mensajeAbuela = abuela.gritar();
        abuela.setSalud(false);

        String resultado = mensajeLobo + "\n" + mensajeAbuela;
        registrar("¡El Lobo Feroz ataca! " + mensajeLobo
                + " La abuela de " + abuela.getEdad()
                + " años está atrapada en su panza.");
        registrar(mensajeAbuela + " Su voz llega amortiguada desde el interior del lobo.");
        return resultado;
    }


    public String accionCaperucitaVisitar()
    {
        boolean resultado = caperucita.visitarAbuela();
        String msg;
        if (resultado)
        {
            msg = "Caperucita Roja logra reunirse con su abuela. "
                + "Las dos se abrazan aliviadas tras la terrible aventura.";
        }
        else
        {
            msg = "Caperucita Roja todavía no puede visitar a su abuela. "
                + "Primero debe ser rescatada por el Leñador.";
        }
        registrar(msg);
        return msg;
    }

    public String accionLlenarCesta()
    {
        Cesta cesta = caperucita.getCesta();
        cesta.setBebida(true);
        cesta.setComida(true);
        String msg = "Caperucita llena su cesta con comida y bebida para la abuela. "
                   + "La cesta está lista: " + (cesta.estaLlena() ? "Sí" : "No");
        registrar(msg);
        return msg;
    }


    public String accionAbuelaGritar()
    {
        String msg = abuela.gritar();
        if (!abuela.isSalud())
        {
            registrar(msg + " Su voz llega apagada desde la panza del lobo. ¡Necesita ayuda urgente!");
        }
        else
        {
            registrar(msg + " La abuela está asustada pero en su casa.");
        }
        return msg;
    }


    public String accionLenadorRescatar()
    {
        String msg = lenador.rescatar()
                + " El valiente Leñador llega justo a tiempo para salvar a Caperucita y a la abuela.";
        caperucita.setRescatada(true);
        abuela.setRescatada(true);
        registrar(msg);
        registrar("Caperucita Roja ha sido rescatada y está a salvo.");
        registrar("La abuela de " + abuela.getEdad() + " años ha sido rescatada y está fuera de peligro.");
        return msg + "\nCaperucita y la abuela han sido rescatadas.";
    }

    public String accionAbrirPanza()
    {
        boolean resultado = lenador.abrirPanza(lobo);
        String msg;
        if (resultado)
        {
            msg = lenador.getNombre() + " toma su hacha con fuerza "
                + "y abre la panza del Lobo Feroz de un certero golpe. "
                + "La abuela sale libre de su oscura prisión.";
        }
        else
        {
            msg = "No es posible abrir la panza: el lobo ya fue derrotado anteriormente.";
        }
        registrar(msg);
        return msg;
    }

    public String accionRellenarPanza()
    {
        boolean resultado = lenador.rellenarPanza(lobo);
        String msg;
        if (resultado)
        {
            msg = lenador.getNombre() + " rellena la panza del lobo con grandes piedras. "
                + "Las cose y el Lobo Feroz, al despertar e intentar huir, "
                + "cae al suelo sin poder levantarse. ¡El villano ha sido derrotado!";
        }
        else
        {
            msg = "No es posible rellenar la panza en este momento.";
        }
        registrar(msg);
        return msg;
    }


    public String getEstadoLobo()
    {
        return lobo.isVivo() ? "Vivo 🔴" : "Derrotado ✅";
    }

    public String getEstadoAbuela()
    {
        if (abuela.isRescatada())   return "Rescatada ✅";
        if (!abuela.isSalud())      return "Atrapada en el lobo 🔴";
        return "En su casa 🏠";
    }

    public String getEstadoCaperucita()
    {
        return caperucita.isRescatada() ? "A salvo ✅" : "En peligro 🔴";
    }

    public String getEstadoCesta()
    {
        Cesta c = caperucita.getCesta();
        if (c.estaLlena())       return "Llena 🧺✅";
        if (c.isComida())        return "Solo comida";
        if (c.isBebida())        return "Solo bebida";
        return "Vacía";
    }

    public ArrayList<Personaje> getPersonajes()
    {
        ArrayList<Personaje> lista = new ArrayList<>();
        lista.add(caperucita);
        lista.add(abuela);
        lista.add(lobo);
        lista.add(lenador);
        return lista;
    }

    public ArrayList<String> getBitacora()
    {
        return bitacora;
    }

    public Bosque getBosque()
    {
        return bosque;
    }

    // ── Utilidades ────────────────────────────────────────────

    private void registrar(String mensaje)
    {
        bitacora.add(mensaje);
    }

    public void reiniciarHistoria()
    {
        bitacora.clear();
        iniciarHistoria();
    }
}