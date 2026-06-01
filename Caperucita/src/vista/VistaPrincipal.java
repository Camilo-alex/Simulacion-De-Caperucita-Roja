package vista;

import controlador.ControladorJuego;
import modelo.Personaje;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

public class VistaPrincipal extends JFrame
{
    // ── Paleta dark mode + cuento ─────────────────────────────
    private static final Color FONDO_OSCURO     = new Color(15, 15, 20);
    private static final Color FONDO_PANEL      = new Color(25, 25, 35);
    private static final Color FONDO_PANEL2     = new Color(30, 18, 18);
    private static final Color FONDO_PANEL3     = new Color(15, 28, 18);
    private static final Color ACENTO_ROJO      = new Color(200, 50, 50);
    private static final Color ACENTO_ROJO_VIVO = new Color(230, 80, 80);
    private static final Color ACENTO_VERDE     = new Color(60, 160, 80);
    private static final Color ACENTO_VERDE2    = new Color(40, 120, 60);
    private static final Color ACENTO_DORADO    = new Color(210, 160, 60);
    private static final Color ACENTO_AZUL      = new Color(80, 130, 200);
    private static final Color TEXTO_PRINCIPAL  = new Color(230, 220, 210);
    private static final Color TEXTO_TENUE      = new Color(140, 130, 120);
    private static final Color BORDE_OSCURO     = new Color(60, 50, 45);
    private static final Color LOG_FONDO        = new Color(10, 12, 8);
    private static final Color LOG_TEXTO        = new Color(160, 210, 140);

    // ── Fuentes ───────────────────────────────────────────────
    private static final Font F_TITULO  = new Font("Serif",      Font.BOLD,  22);
    private static final Font F_SUBTIT  = new Font("SansSerif",  Font.BOLD,  12);
    private static final Font F_NORMAL  = new Font("SansSerif",  Font.PLAIN, 12);
    private static final Font F_BOTON   = new Font("SansSerif",  Font.BOLD,  12);
    private static final Font F_LOG     = new Font("Monospaced", Font.PLAIN, 12);
    private static final Font F_ESTADO  = new Font("SansSerif",  Font.PLAIN, 13);

    // ── Controlador ───────────────────────────────────────────
    private ControladorJuego controlador;

    // ── Componentes de estado ─────────────────────────────────
    private JLabel lblLobo;
    private JLabel lblAbuela;
    private JLabel lblCaperucita;
    private JLabel lblCesta;

    // ── Bitácora ──────────────────────────────────────────────
    private JTextArea areaBitacora;

    // ── Lista de personajes ───────────────────────────────────
    private DefaultListModel<String> modeloLista;
    private JList<String> listaPersonajes;

    // ─────────────────────────────────────────────────────────
    public VistaPrincipal()
    {
        // CRÍTICO: desactivar Look & Feel del sistema antes de crear componentes
        // para que los colores de botones se apliquen correctamente en Windows/Mac
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        controlador = new ControladorJuego();
        configurarVentana();
        construirUI();
        actualizarEstado();
    }

    // ── Configuración de ventana ──────────────────────────────
    private void configurarVentana()
    {
        setTitle("Caperucita Roja — Historia Interactiva");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        getContentPane().setBackground(FONDO_OSCURO);
    }

    // ── Construcción de la UI ─────────────────────────────────
    private void construirUI()
    {
        setLayout(new BorderLayout(8, 8));
        JPanel wrap = new JPanel(new BorderLayout(8, 8));
        wrap.setBackground(FONDO_OSCURO);
        wrap.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        wrap.add(crearPanelTitulo(),  BorderLayout.NORTH);
        wrap.add(crearPanelCentral(), BorderLayout.CENTER);
        wrap.add(crearPanelLog(),     BorderLayout.SOUTH);

        add(wrap);
    }

    // ── Panel título ──────────────────────────────────────────
    private JPanel crearPanelTitulo()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO_PANEL2);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACENTO_ROJO, 1),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        JLabel titulo = new JLabel("Caperucita Roja — Historia Interactiva", SwingConstants.LEFT);
        titulo.setFont(F_TITULO);
        titulo.setForeground(ACENTO_ROJO_VIVO);

        JLabel sub = new JLabel("Dark Mode  ·  MVC Java Swing", SwingConstants.RIGHT);
        sub.setFont(F_NORMAL);
        sub.setForeground(TEXTO_TENUE);

        panel.add(titulo, BorderLayout.WEST);
        panel.add(sub,    BorderLayout.EAST);
        return panel;
    }

    // ── Panel central ─────────────────────────────────────────
    private JPanel crearPanelCentral()
    {
        JPanel panel = new JPanel(new GridLayout(1, 3, 8, 0));
        panel.setBackground(FONDO_OSCURO);
        panel.add(crearPanelAcciones());
        panel.add(crearPanelEstado());
        panel.add(crearPanelPersonajes());
        return panel;
    }

    // ── Panel de acciones ─────────────────────────────────────
    private JPanel crearPanelAcciones()
    {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(FONDO_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
            crearBorde("Acciones", ACENTO_DORADO),
            BorderFactory.createEmptyBorder(4, 8, 8, 8)
        ));

        // ── Lobo ──
        panel.add(crearSubtitulo("Lobo Feroz", ACENTO_ROJO_VIVO));
        panel.add(Box.createVerticalStrut(5));
        panel.add(crearBoton("Hablar",      ACENTO_ROJO,          e -> ejecutar(controlador.accionLoboHablar())));
        panel.add(Box.createVerticalStrut(4));
        panel.add(crearBoton("Disfrazarse", ACENTO_ROJO,          e -> ejecutar(controlador.accionLoboDisfrazarse())));
        panel.add(Box.createVerticalStrut(4));
        panel.add(crearBoton("Correr",      ACENTO_ROJO,          e -> ejecutar(controlador.accionLoboCorrer())));
        panel.add(Box.createVerticalStrut(4));
        panel.add(crearBoton("Tragar",      new Color(130, 20, 20), e -> ejecutar(controlador.accionLoboTragar())));

        panel.add(Box.createVerticalStrut(10));
        panel.add(separador());

        // ── Caperucita ──
        panel.add(crearSubtitulo("Caperucita Roja", ACENTO_DORADO));
        panel.add(Box.createVerticalStrut(5));
        panel.add(crearBoton("Llenar cesta",   new Color(160, 100, 10), e -> ejecutar(controlador.accionLlenarCesta())));
        panel.add(Box.createVerticalStrut(4));
        panel.add(crearBoton("Visitar abuela", new Color(160, 100, 10), e -> ejecutar(controlador.accionCaperucitaVisitar())));

        panel.add(Box.createVerticalStrut(10));
        panel.add(separador());

        // ── Abuela ──
        panel.add(crearSubtitulo("Abuela", ACENTO_AZUL));
        panel.add(Box.createVerticalStrut(5));
        panel.add(crearBoton("Gritar", ACENTO_AZUL, e -> ejecutar(controlador.accionAbuelaGritar())));

        panel.add(Box.createVerticalStrut(10));
        panel.add(separador());

        // ── Lenador ──
        panel.add(crearSubtitulo("Lenador", ACENTO_VERDE));
        panel.add(Box.createVerticalStrut(5));
        panel.add(crearBoton("Rescatar",       ACENTO_VERDE2, e -> ejecutar(controlador.accionLenadorRescatar())));
        panel.add(Box.createVerticalStrut(4));
        panel.add(crearBoton("Abrir panza",    ACENTO_VERDE2, e -> ejecutar(controlador.accionAbrirPanza())));
        panel.add(Box.createVerticalStrut(4));
        panel.add(crearBoton("Rellenar panza", ACENTO_VERDE2, e -> ejecutar(controlador.accionRellenarPanza())));

        panel.add(Box.createVerticalGlue());
        return panel;
    }

    // ── Panel de estado ───────────────────────────────────────
    private JPanel crearPanelEstado()
    {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(FONDO_PANEL3);
        panel.setBorder(BorderFactory.createCompoundBorder(
            crearBorde("Estado actual", ACENTO_VERDE),
            BorderFactory.createEmptyBorder(4, 8, 8, 8)
        ));

        panel.add(Box.createVerticalStrut(8));
        panel.add(crearSubtitulo("Personajes", ACENTO_VERDE));
        panel.add(Box.createVerticalStrut(8));

        lblLobo       = crearLabelEstado("Lobo:  ...");
        lblAbuela     = crearLabelEstado("Abuela:  ...");
        lblCaperucita = crearLabelEstado("Caperucita:  ...");
        lblCesta      = crearLabelEstado("Cesta:  ...");

        panel.add(tarjetaEstado(lblLobo));
        panel.add(Box.createVerticalStrut(5));
        panel.add(tarjetaEstado(lblAbuela));
        panel.add(Box.createVerticalStrut(5));
        panel.add(tarjetaEstado(lblCaperucita));
        panel.add(Box.createVerticalStrut(5));
        panel.add(tarjetaEstado(lblCesta));

        panel.add(Box.createVerticalStrut(14));
        panel.add(separador());

        panel.add(crearSubtitulo("Bosque", ACENTO_VERDE));
        panel.add(Box.createVerticalStrut(8));

        JLabel lBosque = new JLabel("Alto: 100.0  |  Ancho: 200.0");
        lBosque.setFont(F_NORMAL);
        lBosque.setForeground(TEXTO_PRINCIPAL);
        lBosque.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lArbol = new JLabel("Arbol del bosque: Pino");
        lArbol.setFont(F_NORMAL);
        lArbol.setForeground(TEXTO_PRINCIPAL);
        lArbol.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(lBosque);
        panel.add(Box.createVerticalStrut(4));
        panel.add(lArbol);
        panel.add(Box.createVerticalGlue());
        return panel;
    }

    // ── Panel de personajes ───────────────────────────────────
    private JPanel crearPanelPersonajes()
    {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setBackground(FONDO_PANEL);
        panel.setBorder(crearBorde("Personajes", ACENTO_DORADO));

        modeloLista     = new DefaultListModel<>();
        listaPersonajes = new JList<>(modeloLista);
        listaPersonajes.setFont(F_ESTADO);
        listaPersonajes.setBackground(new Color(20, 20, 28));
        listaPersonajes.setForeground(TEXTO_PRINCIPAL);
        listaPersonajes.setSelectionBackground(new Color(80, 40, 10));
        listaPersonajes.setSelectionForeground(ACENTO_DORADO);
        listaPersonajes.setFixedCellHeight(36);

        JScrollPane scroll = new JScrollPane(listaPersonajes);
        scroll.setBorder(BorderFactory.createLineBorder(BORDE_OSCURO));
        scroll.getViewport().setBackground(new Color(20, 20, 28));
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ── Panel de bitácora ─────────────────────────────────────
    private JPanel crearPanelLog()
    {
        JPanel panel = new JPanel(new BorderLayout(8, 0));
        panel.setBackground(FONDO_OSCURO);
        panel.setBorder(crearBorde("Bitacora de eventos", ACENTO_DORADO));
        panel.setPreferredSize(new Dimension(0, 170));

        areaBitacora = new JTextArea();
        areaBitacora.setEditable(false);
        areaBitacora.setFont(F_LOG);
        areaBitacora.setBackground(LOG_FONDO);
        areaBitacora.setForeground(LOG_TEXTO);
        areaBitacora.setMargin(new Insets(6, 10, 6, 10));
        areaBitacora.setLineWrap(true);
        areaBitacora.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaBitacora);
        scroll.setBorder(BorderFactory.createLineBorder(BORDE_OSCURO));
        panel.add(scroll, BorderLayout.CENTER);

        JButton btnReiniciar = crearBoton("Reiniciar historia", ACENTO_ROJO, e ->
        {
            controlador.reiniciarHistoria();
            actualizarEstado();
            areaBitacora.setText(">> Historia reiniciada.\n");
        });
        btnReiniciar.setMaximumSize(new Dimension(180, 36));
        btnReiniciar.setPreferredSize(new Dimension(180, 36));

        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 6));
        panelBtn.setBackground(FONDO_OSCURO);
        panelBtn.add(btnReiniciar);
        panel.add(panelBtn, BorderLayout.EAST);
        return panel;
    }

    // ── Helpers ───────────────────────────────────────────────

    /** Crea un boton con color de fondo garantizado (compatible con cross-platform L&F) */
    private JButton crearBoton(String texto, Color fondo, java.awt.event.ActionListener accion)
    {
        JButton btn = new JButton(texto)
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Fondo del botón
                g2.setColor(getModel().isPressed()
                    ? fondo.darker().darker()
                    : getModel().isRollover() ? fondo.brighter() : fondo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                // Borde
                g2.setColor(fondo.darker());
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 6, 6);
                g2.dispose();
                // Texto
                super.paintComponent(g);
            }
        };
        btn.setFont(F_BOTON);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(false);          // el pintado custom maneja el fondo
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(200, 32));
        btn.setPreferredSize(new Dimension(180, 32));
        btn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(accion);
        return btn;
    }

    private JLabel crearSubtitulo(String texto, Color color)
    {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setFont(F_SUBTIT);
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        lbl.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        return lbl;
    }

    private JLabel crearLabelEstado(String texto)
    {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(F_ESTADO);
        lbl.setForeground(TEXTO_PRINCIPAL);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;
    }

    private JPanel tarjetaEstado(JLabel lbl)
    {
        JPanel t = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        t.setBackground(new Color(30, 42, 30));
        t.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        t.setBorder(BorderFactory.createMatteBorder(0, 3, 0, 0, ACENTO_VERDE2));
        t.add(lbl);
        return t;
    }

    private TitledBorder crearBorde(String titulo, Color color)
    {
        TitledBorder b = BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(color, 1), titulo
        );
        b.setTitleFont(F_SUBTIT);
        b.setTitleColor(color);
        return b;
    }

    private JSeparator separador()
    {
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(70, 60, 55));
        sep.setBackground(new Color(70, 60, 55));
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        return sep;
    }

    // ── Actualización del estado visual ──────────────────────

    private void actualizarEstado()
    {
        lblLobo.setText("Lobo:  " + controlador.getEstadoLobo());
        lblAbuela.setText("Abuela:  " + controlador.getEstadoAbuela());
        lblCaperucita.setText("Caperucita:  " + controlador.getEstadoCaperucita());
        lblCesta.setText("Cesta:  " + controlador.getEstadoCesta());
        actualizarListaPersonajes();
        actualizarBitacora();
    }

    private void actualizarListaPersonajes()
    {
        modeloLista.clear();
        ArrayList<Personaje> personajes = controlador.getPersonajes();
        for (Personaje p : personajes)
        {
            modeloLista.addElement("  " + p.getNombre() + "   [" + p.getTipo() + "]");
        }
    }

    private void actualizarBitacora()
    {
        StringBuilder sb = new StringBuilder();
        for (String linea : controlador.getBitacora())
        {
            sb.append(">>  ").append(linea).append("\n");
        }
        areaBitacora.setText(sb.toString());
        areaBitacora.setCaretPosition(areaBitacora.getDocument().getLength());
    }

    private void ejecutar(String resultado)
    {
        actualizarEstado();
    }
}
