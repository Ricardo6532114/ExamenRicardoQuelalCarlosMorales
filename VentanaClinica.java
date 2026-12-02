package veterinaria;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.border.BevelBorder;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class VentanaClinica extends JFrame {
    private static final Color NAVY = new Color(24, 39, 67);
    private static final Color NAVY_LIGHT = new Color(36, 55, 87);
    private static final Color BACKGROUND = new Color(244, 247, 251);
    private static final Color CARD = Color.WHITE;
    private static final Color TEXT = new Color(35, 46, 65);
    private static final Color MUTED = new Color(117, 129, 148);
    private static final Color TEAL = new Color(22, 151, 139);
    private static final Color BLUE = new Color(66, 117, 205);
    private static final Color ORANGE = new Color(226, 151, 52);

    private final Clinica clinica = new Clinica();
    private final CardLayout contentLayout = new CardLayout();
    private final JPanel content = new JPanel(contentLayout);
    private final DefaultTableModel pacientesModel = crearModeloPacientes();
    private final DefaultTableModel agendaModel = crearModeloAgenda();
    private final JLabel fechaLabel = new JLabel();
    private final JLabel estadoLabel = new JLabel("● Sistema operativo");
    private final JLabel recaudacionValor = new JLabel("$0.00");
    private final JLabel atencionesValor = new JLabel("0");
    private final JLabel turnosLibresValor = new JLabel("0");
    private final JLabel vacunasValor = new JLabel("0");

    public VentanaClinica() {
        setTitle("San Roque | Gestión veterinaria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 680));
        setSize(1180, 760);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        add(crearBarraLateral(), BorderLayout.WEST);
        add(crearZonaPrincipal(), BorderLayout.CENTER);

        content.add(crearDashboard(), "dashboard");
        content.add(crearPaginaPacientes(), "pacientes");
        content.add(crearPaginaAgenda(), "agenda");

        actualizarFecha();
        actualizarDatos();
        mostrarPagina("dashboard");
    }

    private JPanel crearBarraLateral() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 2, new Color(15, 27, 48)));

        JPanel marca = new JPanel(new BorderLayout());
        marca.setOpaque(false);
        marca.setBorder(new EmptyBorder(27, 22, 26, 15));
        JLabel icono = new JLabel("SR", SwingConstants.CENTER);
        icono.setOpaque(true);
        icono.setBackground(TEAL);
        icono.setForeground(Color.WHITE);
        icono.setFont(new Font("SansSerif", Font.BOLD, 18));
        icono.setPreferredSize(new Dimension(43, 43));
        JLabel nombre = new JLabel("<html><b>San Roque</b><br><span style='font-size:10px'>CLÍNICA VETERINARIA</span></html>");
        nombre.setForeground(Color.WHITE);
        nombre.setBorder(new EmptyBorder(0, 12, 0, 0));
        marca.add(icono, BorderLayout.WEST);
        marca.add(nombre, BorderLayout.CENTER);
        sidebar.add(marca, BorderLayout.NORTH);

        JPanel navegacion = new JPanel(new GridLayout(0, 1, 0, 7));
        navegacion.setOpaque(false);
        navegacion.setBorder(new EmptyBorder(6, 12, 0, 12));
        agregarNavegacion(navegacion, "▦   Panel gerencial", "dashboard");
        agregarNavegacion(navegacion, "♙   Pacientes", "pacientes");
        agregarNavegacion(navegacion, "▣   Agenda", "agenda");
        sidebar.add(navegacion, BorderLayout.CENTER);

        JPanel pie = new JPanel(new BorderLayout());
        pie.setOpaque(false);
        pie.setBorder(new EmptyBorder(16, 20, 20, 15));
        JLabel usuario = new JLabel("<html><b>Administración</b><br><font color='#AEBBD0'>Recepción y gerencia</font></html>");
        usuario.setForeground(Color.WHITE);
        pie.add(usuario, BorderLayout.CENTER);
        sidebar.add(pie, BorderLayout.SOUTH);
        return sidebar;
    }

    private void agregarNavegacion(JPanel panel, String texto, String pagina) {
        JButton boton = new JButton(texto);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setForeground(new Color(225, 233, 244));
        boton.setBackground(NAVY);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.RAISED,
                        NAVY_LIGHT, NAVY, new Color(14, 24, 42), new Color(19, 32, 54)),
                new EmptyBorder(10, 11, 10, 8)));
        boton.setFocusPainted(false);
        boton.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        boton.addActionListener(evento -> mostrarPagina(pagina));
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evento) {
                boton.setBackground(NAVY_LIGHT);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evento) {
                boton.setBackground(NAVY);
            }
        });
        panel.add(boton);
    }

    private JPanel crearZonaPrincipal() {
        JPanel zona = new JPanel(new BorderLayout());
        zona.setBackground(BACKGROUND);
        zona.add(crearBarraSuperior(), BorderLayout.NORTH);
        zona.add(content, BorderLayout.CENTER);
        return zona;
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new BorderLayout());
        barra.setBackground(CARD);
        barra.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.LOWERED,
                        new Color(255, 255, 255), new Color(238, 241, 246),
                        new Color(202, 210, 221), new Color(218, 224, 232)),
                new EmptyBorder(15, 28, 15, 28)));
        fechaLabel.setForeground(MUTED);
        fechaLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        estadoLabel.setForeground(TEAL);
        estadoLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        barra.add(fechaLabel, BorderLayout.WEST);
        barra.add(estadoLabel, BorderLayout.EAST);
        return barra;
    }

    private JPanel crearDashboard() {
        JPanel pagina = new JPanel(new BorderLayout(0, 20));
        pagina.setBackground(BACKGROUND);
        pagina.setBorder(new EmptyBorder(27, 30, 26, 30));

        JPanel contenidoSuperior = new JPanel(new BorderLayout(0, 18));
        contenidoSuperior.setOpaque(false);
        contenidoSuperior.add(crearEncabezado("Panel gerencial", "Resumen operativo de la clínica"), BorderLayout.NORTH);

        JPanel tarjetas = new JPanel(new GridLayout(1, 4, 14, 0));
        tarjetas.setOpaque(false);
        tarjetas.add(crearTarjeta("RECAUDACIÓN DEL DÍA", recaudacionValor, "Ingresos confirmados", TEAL));
        tarjetas.add(crearTarjeta("ATENCIONES", atencionesValor, "Pacientes atendidos", BLUE));
        tarjetas.add(crearTarjeta("TURNOS LIBRES", turnosLibresValor, "Disponibles hoy", ORANGE));
        tarjetas.add(crearTarjeta("VACUNAS", vacunasValor, "Aplicadas hoy", new Color(132, 93, 190)));
        contenidoSuperior.add(tarjetas, BorderLayout.CENTER);
        pagina.add(contenidoSuperior, BorderLayout.NORTH);

        JPanel zonaTablas = new JPanel(new GridLayout(1, 2, 16, 0));
        zonaTablas.setOpaque(false);
        zonaTablas.add(crearTarjetaTabla("Agenda de hoy", "Próximos turnos y estado", crearTabla(agendaModel)));
        zonaTablas.add(crearTarjetaTabla("Pacientes registrados", "Vista rápida de pacientes", crearTabla(pacientesModel)));
        pagina.add(zonaTablas, BorderLayout.CENTER);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        acciones.setOpaque(false);
        JButton registrar = crearBoton("＋  Registrar paciente", TEAL);
        registrar.addActionListener(evento -> registrarPaciente());
        JButton atender = crearBoton("Atender y cobrar", NAVY);
        atender.addActionListener(evento -> atenderYCobrar());
        JButton resumen = crearBoton("Ver resumen diario", Color.WHITE);
        resumen.addActionListener(evento -> mostrarResumen());
        acciones.add(registrar);
        acciones.add(atender);
        acciones.add(resumen);
        pagina.add(acciones, BorderLayout.SOUTH);
        return pagina;
    }

    private JPanel crearPaginaPacientes() {
        JPanel pagina = new JPanel(new BorderLayout(0, 20));
        pagina.setBackground(BACKGROUND);
        pagina.setBorder(new EmptyBorder(27, 30, 28, 30));
        pagina.add(crearEncabezado("Pacientes", "Directorio de pacientes y sus responsables"), BorderLayout.NORTH);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 15));
        cuerpo.setOpaque(false);
        JPanel controles = new JPanel(new BorderLayout(12, 0));
        controles.setOpaque(false);
        JTextField busqueda = new JTextField();
        busqueda.setToolTipText("Buscar por paciente, dueño, especie o ficha");
        busqueda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.LOWERED,
                        new Color(195, 204, 216), new Color(218, 225, 234),
                        Color.WHITE, new Color(246, 248, 251)),
                new EmptyBorder(8, 10, 8, 10)));
        busqueda.addActionListener(evento -> filtrarPacientes(busqueda.getText()));
        JButton buscar = crearBoton("Buscar", NAVY);
        buscar.addActionListener(evento -> filtrarPacientes(busqueda.getText()));
        JButton todos = crearBoton("Mostrar todos", Color.WHITE);
        todos.setForeground(TEXT);
        todos.addActionListener(evento -> {
            busqueda.setText("");
            actualizarTablaPacientes(clinica.getPacientes());
        });
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        botones.setOpaque(false);
        botones.add(buscar);
        botones.add(todos);
        controles.add(busqueda, BorderLayout.CENTER);
        controles.add(botones, BorderLayout.EAST);
        cuerpo.add(controles, BorderLayout.NORTH);
        JTable tablaPacientes = crearTabla(pacientesModel);
        cuerpo.add(crearTarjetaTabla("Listado general", "Seleccione un paciente para editarlo o eliminarlo",
                tablaPacientes), BorderLayout.CENTER);
        pagina.add(cuerpo, BorderLayout.CENTER);

        JButton registrar = crearBoton("＋  Nuevo paciente", TEAL);
        registrar.addActionListener(evento -> registrarPaciente());
        JButton editar = crearBoton("Editar paciente", BLUE);
        editar.addActionListener(evento -> editarPaciente(tablaPacientes));
        JButton eliminar = crearBoton("Eliminar paciente", new Color(190, 65, 72));
        eliminar.addActionListener(evento -> eliminarPaciente(tablaPacientes));
        JPanel pie = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        pie.setOpaque(false);
        pie.add(registrar);
        pie.add(editar);
        pie.add(eliminar);
        pagina.add(pie, BorderLayout.SOUTH);
        return pagina;
    }

    private JPanel crearPaginaAgenda() {
        JPanel pagina = new JPanel(new BorderLayout(0, 20));
        pagina.setBackground(BACKGROUND);
        pagina.setBorder(new EmptyBorder(27, 30, 28, 30));
        pagina.add(crearEncabezado("Agenda", "Control de turnos diarios · 09:00 a 16:00"), BorderLayout.NORTH);
        pagina.add(crearTarjetaTabla("Turnos de hoy", "Cada horario admite un solo paciente", crearTabla(agendaModel)), BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        botones.setOpaque(false);
        JButton actualizar = crearBoton("Actualizar agenda", Color.WHITE);
        actualizar.setForeground(TEXT);
        actualizar.addActionListener(evento -> actualizarDatos());
        JButton atender = crearBoton("Atender y cobrar", TEAL);
        atender.addActionListener(evento -> atenderYCobrar());
        botones.add(actualizar);
        botones.add(atender);
        pagina.add(botones, BorderLayout.SOUTH);
        return pagina;
    }

    private JPanel crearEncabezado(String titulo, String subtitulo) {
        JPanel encabezado = new JPanel(new BorderLayout(0, 5));
        encabezado.setOpaque(false);
        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        tituloLabel.setForeground(TEXT);
        JLabel subtituloLabel = new JLabel(subtitulo);
        subtituloLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtituloLabel.setForeground(MUTED);
        encabezado.add(tituloLabel, BorderLayout.NORTH);
        encabezado.add(subtituloLabel, BorderLayout.CENTER);
        return encabezado;
    }

    private JPanel crearTarjeta(String titulo, JLabel valorLabel, String detalle, Color acento) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 10));
        tarjeta.setBackground(CARD);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createBevelBorder(BevelBorder.RAISED,
                                Color.WHITE, new Color(231, 236, 243),
                                new Color(188, 198, 211), new Color(211, 219, 229)),
                        BorderFactory.createMatteBorder(0, 4, 0, 0, acento)),
                new EmptyBorder(15, 13, 14, 13)));
        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        tituloLabel.setForeground(MUTED);
        valorLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        valorLabel.setForeground(TEXT);
        JLabel detalleLabel = new JLabel(detalle);
        detalleLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        detalleLabel.setForeground(MUTED);
        JPanel textos = new JPanel(new BorderLayout(0, 5));
        textos.setOpaque(false);
        textos.add(valorLabel, BorderLayout.NORTH);
        textos.add(detalleLabel, BorderLayout.CENTER);
        tarjeta.add(tituloLabel, BorderLayout.NORTH);
        tarjeta.add(textos, BorderLayout.CENTER);
        return tarjeta;
    }

    private JPanel crearTarjetaTabla(String titulo, String subtitulo, JTable tabla) {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.RAISED,
                        Color.WHITE, new Color(232, 237, 244),
                        new Color(187, 198, 212), new Color(209, 218, 229)),
                new EmptyBorder(13, 13, 12, 13)));
        JPanel tituloPanel = new JPanel(new BorderLayout(0, 4));
        tituloPanel.setOpaque(false);
        JLabel tituloLabel = new JLabel(titulo);
        tituloLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        tituloLabel.setForeground(TEXT);
        JLabel subtituloLabel = new JLabel(subtitulo);
        subtituloLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subtituloLabel.setForeground(MUTED);
        tituloPanel.add(tituloLabel, BorderLayout.NORTH);
        tituloPanel.add(subtituloLabel, BorderLayout.CENTER);
        panel.add(tituloPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JTable crearTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(30);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tabla.setForeground(TEXT);
        tabla.setGridColor(new Color(235, 239, 244));
        tabla.setShowVerticalLines(false);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);
        JTableHeader header = tabla.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 11));
        header.setForeground(MUTED);
        header.setBackground(new Color(248, 250, 252));
        header.setPreferredSize(new Dimension(0, 32));
        header.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED,
                Color.WHITE, new Color(231, 236, 243),
                new Color(193, 203, 216), new Color(215, 222, 231)));
        return tabla;
    }

    private DefaultTableModel crearModeloPacientes() {
        return new DefaultTableModel(
                new Object[]{"Ficha", "Paciente", "Especie", "Edad", "Peso", "Dueño", "Teléfono"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private DefaultTableModel crearModeloAgenda() {
        return new DefaultTableModel(new Object[]{"Hora", "Estado", "Paciente", "Dueño"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private JButton crearBoton(String texto, Color fondo) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setForeground(Color.WHITE);
        boton.setBackground(fondo);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createBevelBorder(BevelBorder.RAISED,
                        fondo.brighter(), fondo, fondo.darker(), fondo.darker().darker()),
                new EmptyBorder(8, 13, 8, 13)));
        boton.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        if (fondo.equals(Color.WHITE)) {
            boton.setForeground(TEXT);
            boton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createBevelBorder(BevelBorder.RAISED,
                            Color.WHITE, new Color(237, 240, 245),
                            new Color(189, 199, 212), new Color(215, 222, 231)),
                    new EmptyBorder(8, 13, 8, 13)));
        }
        return boton;
    }

    private void mostrarPagina(String pagina) {
        contentLayout.show(content, pagina);
        actualizarDatos();
    }

    private void actualizarFecha() {
        String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", new Locale("es", "ES")));
        fechaLabel.setText(fecha.substring(0, 1).toUpperCase(new Locale("es", "ES")) + fecha.substring(1));
    }

    private void actualizarDatos() {
        actualizarTablaPacientes(clinica.getPacientes());
        agendaModel.setRowCount(0);
        for (int i = 0; i < Clinica.CANTIDAD_TURNOS; i++) {
            boolean ocupado = clinica.estaOcupado(i);
            Cita cita = clinica.getCitaTurno(i);
            agendaModel.addRow(new Object[]{
                    Clinica.getHoraTurno(i),
                    ocupado ? "Ocupado" : "Disponible",
                    ocupado ? cita.getPaciente().getNombre() : "—",
                    ocupado ? cita.getPaciente().getNombreDueno() : "—"
            });
        }

        ResumenDiario resumen = clinica.generarResumen();
        int turnosLibres = Clinica.CANTIDAD_TURNOS - resumen.getTotalAtenciones();
        recaudacionValor.setText(dinero(resumen.getRecaudacion()));
        atencionesValor.setText(String.valueOf(resumen.getTotalAtenciones()));
        turnosLibresValor.setText(String.valueOf(turnosLibres));
        vacunasValor.setText(String.valueOf(resumen.getTotalVacunas()));
    }

    private void actualizarTablaPacientes(List<Paciente> pacientes) {
        pacientesModel.setRowCount(0);
        for (Paciente paciente : pacientes) {
            pacientesModel.addRow(new Object[]{
                    paciente.getNumeroFicha(),
                    paciente.getNombre(),
                    paciente.getEspecie(),
                    paciente.getEdad() + " años",
                    paciente.getPesoKg().stripTrailingZeros().toPlainString() + " kg",
                    paciente.getNombreDueno(),
                    paciente.getTelefonoDueno()
            });
        }
    }

    private Paciente obtenerPacienteSeleccionado(JTable tabla) {
        int filaSeleccionada = tabla.getSelectedRow();
        if (filaSeleccionada < 0) {
            mostrarError("Seleccione un paciente de la tabla.");
            return null;
        }
        int filaModelo = tabla.convertRowIndexToModel(filaSeleccionada);
        int ficha = ((Number) pacientesModel.getValueAt(filaModelo, 0)).intValue();
        Paciente paciente = clinica.buscarPorFicha(ficha);
        if (paciente == null) {
            mostrarError("El paciente seleccionado ya no está registrado.");
        }
        return paciente;
    }

    private void editarPaciente(JTable tabla) {
        Paciente paciente = obtenerPacienteSeleccionado(tabla);
        if (paciente == null) {
            return;
        }
        JTextField nombre = new JTextField(paciente.getNombre(), 16);
        JComboBox<String> especie = new JComboBox<>(new String[]{"Perro", "Gato", "Conejo"});
        especie.setSelectedItem(paciente.getEspecie());
        JTextField edad = new JTextField(String.valueOf(paciente.getEdad()), 6);
        JTextField peso = new JTextField(paciente.getPesoKg().stripTrailingZeros().toPlainString(), 6);
        JTextField dueno = new JTextField(paciente.getNombreDueno(), 16);
        JTextField telefono = new JTextField(paciente.getTelefonoDueno(), 16);
        JPanel formulario = crearFormulario(
                new String[]{"Nombre (solo letras)", "Especie", "Edad (no negativa)",
                        "Peso (mayor que 0)", "Dueño (solo letras)", "Teléfono (máx. 10 dígitos)"},
                new Component[]{nombre, especie, edad, peso, dueno, telefono});
        int resultado = JOptionPane.showConfirmDialog(this, formulario,
                "Editar ficha #" + paciente.getNumeroFicha(), JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (resultado != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            clinica.editarPaciente(
                    paciente.getNumeroFicha(),
                    String.valueOf(especie.getSelectedItem()),
                    nombre.getText(),
                    Integer.parseInt(edad.getText().trim()),
                    new BigDecimal(peso.getText().trim().replace(',', '.')),
                    dueno.getText(),
                    telefono.getText());
            actualizarDatos();
            JOptionPane.showMessageDialog(this, "Los datos del paciente fueron actualizados.",
                    "Edición completada", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            mostrarError("La edad y el peso deben ser números válidos.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void eliminarPaciente(JTable tabla) {
        Paciente paciente = obtenerPacienteSeleccionado(tabla);
        if (paciente == null) {
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar a " + paciente.getNombre() + " (ficha #" + paciente.getNumeroFicha()
                        + ") del directorio?\nLas atenciones ya registradas se conservarán en el resumen.",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            clinica.eliminarPaciente(paciente.getNumeroFicha());
            actualizarDatos();
            JOptionPane.showMessageDialog(this, "Paciente eliminado del directorio.",
                    "Eliminación completada", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void filtrarPacientes(String texto) {
        String filtro = texto.trim().toLowerCase(new Locale("es", "ES"));
        java.util.ArrayList<Paciente> resultado = new java.util.ArrayList<>();
        for (Paciente paciente : clinica.getPacientes()) {
            String datos = (paciente.getNombre() + " " + paciente.getEspecie() + " "
                    + paciente.getNombreDueno() + " " + paciente.getNumeroFicha()).toLowerCase(new Locale("es", "ES"));
            if (datos.contains(filtro)) {
                resultado.add(paciente);
            }
        }
        actualizarTablaPacientes(resultado);
    }

    private void registrarPaciente() {
        JTextField nombre = new JTextField(16);
        nombre.setToolTipText("Solo letras y espacios");
        JComboBox<String> especie = new JComboBox<>(new String[]{"Perro", "Gato", "Conejo"});
        JTextField edad = new JTextField(6);
        JTextField peso = new JTextField(6);
        peso.setToolTipText("Debe ser mayor que cero");
        JTextField dueno = new JTextField(16);
        dueno.setToolTipText("Solo letras y espacios");
        JTextField telefono = new JTextField(16);
        telefono.setToolTipText("Solo dígitos, máximo 10");
        JPanel formulario = crearFormulario(
                new String[]{"Nombre (solo letras)", "Especie", "Edad (no negativa)",
                        "Peso (mayor que 0)", "Dueño (solo letras)", "Teléfono (máx. 10 dígitos)"},
                new Component[]{nombre, especie, edad, peso, dueno, telefono});
        int resultado = JOptionPane.showConfirmDialog(this, formulario, "Registrar paciente",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resultado != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            Paciente paciente = clinica.registrarPaciente(
                    String.valueOf(especie.getSelectedItem()),
                    nombre.getText(),
                    Integer.parseInt(edad.getText().trim()),
                    new BigDecimal(peso.getText().trim().replace(',', '.')),
                    dueno.getText(),
                    telefono.getText());
            actualizarDatos();
            JOptionPane.showMessageDialog(this, "Paciente registrado con ficha #" + paciente.getNumeroFicha() + ".",
                    "Registro completado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            mostrarError("La edad y el peso deben ser números válidos.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private JPanel crearFormulario(String[] etiquetas, Component[] campos) {
        JPanel formulario = new JPanel(new GridLayout(etiquetas.length, 2, 10, 10));
        formulario.setBorder(new EmptyBorder(10, 10, 10, 10));
        for (int i = 0; i < etiquetas.length; i++) {
            JLabel etiqueta = new JLabel(etiquetas[i]);
            etiqueta.setForeground(TEXT);
            formulario.add(etiqueta);
            formulario.add(campos[i]);
        }
        return formulario;
    }

    private void atenderYCobrar() {
        actualizarDatos();
        JTextField ficha = new JTextField(8);
        JComboBox<String> turno = new JComboBox<>();
        for (int i = 0; i < Clinica.CANTIDAD_TURNOS; i++) {
            if (!clinica.estaOcupado(i)) {
                turno.addItem((i + 1) + " - " + Clinica.getHoraTurno(i));
            }
        }
        JComboBox<Integer> vacunas = new JComboBox<>(new Integer[]{0, 1, 2, 3});
        if (turno.getItemCount() == 0) {
            mostrarError("No quedan turnos disponibles para hoy.");
            return;
        }
        JPanel formulario = crearFormulario(
                new String[]{"Turno disponible", "Ficha del paciente", "Vacunas"},
                new Component[]{turno, ficha, vacunas});
        int resultado = JOptionPane.showConfirmDialog(this, formulario, "Registrar atención y cobro",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resultado != JOptionPane.OK_OPTION) {
            return;
        }
        try {
            int numeroTurno = Integer.parseInt(String.valueOf(turno.getSelectedItem()).split(" - ")[0]) - 1;
            Cita cita = clinica.atenderYCobrar(numeroTurno, Integer.parseInt(ficha.getText().trim()),
                    (Integer) vacunas.getSelectedItem());
            actualizarDatos();
            String recibo = "Atención registrada para " + cita.getPaciente().getNombre()
                    + " a las " + Clinica.getHoraTurno(cita.getNumeroTurno())
                    + "\n\nConsulta: " + dinero(cita.getCostoConsulta())
                    + "\nVacunas: " + dinero(cita.getCostoVacunas())
                    + "\nTotal: " + dinero(cita.getTotal());
            JOptionPane.showMessageDialog(this, recibo, "Cobro completado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            mostrarError("Ingrese un número de ficha válido.");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void mostrarResumen() {
        ResumenDiario resumen = clinica.generarResumen();
        String mensaje = "Recaudación total: " + dinero(resumen.getRecaudacion())
                + "\nAtenciones realizadas: " + resumen.getTotalAtenciones()
                + "\nPerros: " + resumen.getAtencionesPerros()
                + "\nGatos: " + resumen.getAtencionesGatos()
                + "\nConejos: " + resumen.getAtencionesConejos()
                + "\nVacunas aplicadas: " + resumen.getTotalVacunas();
        JOptionPane.showMessageDialog(this, mensaje, "Resumen gerencial del día", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Atención", JOptionPane.WARNING_MESSAGE);
    }

    private String dinero(BigDecimal valor) {
        return String.format(Locale.US, "$%.2f", valor);
    }
}
