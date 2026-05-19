package view;

import core.Ingreso;
import core.GestorFinanzas;
import core.Movimiento;
import core.Egreso;
import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    private final GestorFinanzas gestor;
    private JTabbedPane tabbedPane;

    // Registro
    private JTextField txtDescripcion;
    private JTextField txtMonto;
    private JTextField txtFecha;
    private JComboBox<String> cmbTipo;
    private JComboBox<String> cmbFuente;
    private JSlider sliderPrioridad;
    private JLabel lblPrioridadValor;
    private JPanel panelDetalle;

    // Historial
    private JTable tablaHistorial;
    private DefaultTableModel modeloTabla;

    public VentanaPrincipal(GestorFinanzas gestor) {
        this.gestor = gestor;
        initComponents();
    }

    private void initComponents() {
        setTitle("MyWallet - Gestión de Finanzas Personales");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 600);
        setMinimumSize(new Dimension(700, 520));
        setLocationRelativeTo(null);

        crearMenuBar();

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabbedPane.addTab("  Registro  ", crearPanelRegistro());
        tabbedPane.addTab("  Historial  ", crearPanelHistorial());

        add(tabbedPane, BorderLayout.CENTER);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  MENÚ
    // ─────────────────────────────────────────────────────────────────────────

    private void crearMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuNavegacion = new JMenu("Navegación");
        JMenuItem itemRegistro = new JMenuItem("Ir a Registro");
        JMenuItem itemHistorial = new JMenuItem("Ir a Historial");
        itemRegistro.addActionListener(e -> tabbedPane.setSelectedIndex(0));
        itemHistorial.addActionListener(e -> tabbedPane.setSelectedIndex(1));
        menuNavegacion.add(itemRegistro);
        menuNavegacion.add(itemHistorial);

        JMenu menuSistema = new JMenu("Sistema");
        JMenuItem itemCerrarSesion = new JMenuItem("Cerrar Sesión");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemCerrarSesion.addActionListener(e -> cerrarSesion());
        itemSalir.addActionListener(e -> System.exit(0));
        menuSistema.add(itemCerrarSesion);
        menuSistema.addSeparator();
        menuSistema.add(itemSalir);

        menuBar.add(menuNavegacion);
        menuBar.add(menuSistema);
        setJMenuBar(menuBar);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  PESTAÑA REGISTRO
    // ─────────────────────────────────────────────────────────────────────────

    private JPanel crearPanelRegistro() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Título
        JLabel lblTitulo = new JLabel("Registrar Nuevo Movimiento");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(45, 62, 80));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 8, 18, 8);
        panel.add(lblTitulo, gbc);
        gbc.gridwidth = 1;
        gbc.insets = new Insets(7, 8, 7, 8);

        // Tipo de movimiento
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(label("Tipo de Movimiento:"), gbc);
        cmbTipo = new JComboBox<>(new String[]{"Ingreso", "Egreso"});
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(cmbTipo, gbc);

        // Descripción
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(label("Descripción:"), gbc);
        txtDescripcion = new JTextField();
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtDescripcion, gbc);

        // Monto
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(label("Monto ($):"), gbc);
        txtMonto = new JTextField();
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtMonto, gbc);

        // Fecha
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        panel.add(label("Fecha:"), gbc);
        txtFecha = new JTextField(LocalDate.now().toString());
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtFecha, gbc);

        // ── Panel dinámico (CardLayout) ──
        panelDetalle = new JPanel(new CardLayout());
        panelDetalle.setOpaque(false);

        // Card Fuente (Ingreso)
        JPanel cardFuente = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        cardFuente.setOpaque(false);
        cardFuente.add(label("Fuente del dinero:  "));
        cmbFuente = new JComboBox<>(new String[]{"Salario", "Remesas", "Regalo", "Freelance", "Otros"});
        cardFuente.add(cmbFuente);

        // Card Prioridad (Egreso)
        JPanel cardPrioridad = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        cardPrioridad.setOpaque(false);
        cardPrioridad.add(label("Prioridad (1-5):  "));
        sliderPrioridad = new JSlider(JSlider.HORIZONTAL, 1, 5, 3);
        sliderPrioridad.setMajorTickSpacing(1);
        sliderPrioridad.setPaintTicks(true);
        sliderPrioridad.setPaintLabels(true);
        sliderPrioridad.setOpaque(false);
        sliderPrioridad.setPreferredSize(new Dimension(180, 48));
        lblPrioridadValor = new JLabel("  Valor: 3");
        sliderPrioridad.addChangeListener(e ->
                lblPrioridadValor.setText("  Valor: " + sliderPrioridad.getValue()));
        cardPrioridad.add(sliderPrioridad);
        cardPrioridad.add(lblPrioridadValor);

        panelDetalle.add(cardFuente, "Ingreso");
        panelDetalle.add(cardPrioridad, "Egreso");

        cmbTipo.addActionListener(e -> {
            CardLayout cl = (CardLayout) panelDetalle.getLayout();
            cl.show(panelDetalle, (String) cmbTipo.getSelectedItem());
        });

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2; gbc.weightx = 1;
        gbc.insets = new Insets(4, 8, 4, 8);
        panel.add(panelDetalle, gbc);

        // Separador
        gbc.gridy = 6;
        gbc.insets = new Insets(10, 8, 10, 8);
        panel.add(new JSeparator(), gbc);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelBotones.setOpaque(false);
        JButton btnGuardar = new JButton("  Guardar  ");
        btnGuardar.setBackground(new Color(26, 188, 156));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        JButton btnLimpiar = new JButton("  Limpiar  ");
        btnLimpiar.setFocusPainted(false);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);

        gbc.gridy = 7;
        gbc.insets = new Insets(0, 8, 8, 8);
        panel.add(panelBotones, gbc);

        // Filler
        gbc.gridy = 8; gbc.weighty = 1;
        panel.add(Box.createVerticalGlue(), gbc);

        btnGuardar.addActionListener(e -> guardarMovimiento());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        return panel;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  PESTAÑA HISTORIAL
    // ─────────────────────────────────────────────────────────────────────────

    private JPanel crearPanelHistorial() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JLabel lblTitulo = new JLabel("Historial de Movimientos");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(45, 62, 80));
        panel.add(lblTitulo, BorderLayout.NORTH);

        String[] columnas = {"Descripción", "Monto ($)", "Fecha", "Tipo", "Detalle Específico"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaHistorial = new JTable(modeloTabla);
        tablaHistorial.setRowHeight(26);
        tablaHistorial.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tablaHistorial.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaHistorial.setSelectionBackground(new Color(26, 188, 156, 70));
        tablaHistorial.setGridColor(new Color(220, 220, 220));
        tablaHistorial.setShowGrid(true);
        tablaHistorial.setIntercellSpacing(new Dimension(1, 1));

        tablaHistorial.getColumnModel().getColumn(0).setPreferredWidth(200);
        tablaHistorial.getColumnModel().getColumn(1).setPreferredWidth(90);
        tablaHistorial.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaHistorial.getColumnModel().getColumn(3).setPreferredWidth(75);
        tablaHistorial.getColumnModel().getColumn(4).setPreferredWidth(170);

        JScrollPane scrollPane = new JScrollPane(tablaHistorial);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  LÓGICA DE GUARDADO Y NAVEGACIÓN
    // ─────────────────────────────────────────────────────────────────────────

    private void guardarMovimiento() {
        String descripcion = txtDescripcion.getText().trim();
        String montoStr    = txtMonto.getText().trim();
        String fecha       = txtFecha.getText().trim();
        String tipo        = (String) cmbTipo.getSelectedItem();

        if (descripcion.isEmpty() || montoStr.isEmpty() || fecha.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor complete todos los campos obligatorios.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double monto;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "El monto debe ser un número válido (ej. 250.00).",
                    "Formato inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (monto <= 0) {
            JOptionPane.showMessageDialog(this,
                    "El monto debe ser mayor a cero.",
                    "Monto inválido", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Movimiento movimiento;
        if ("Ingreso".equals(tipo)) {
            String fuente = (String) cmbFuente.getSelectedItem();
            movimiento = new Ingreso(descripcion, monto, fecha, fuente);
        } else {
            movimiento = new Egreso(descripcion, monto, fecha, sliderPrioridad.getValue());
        }

        gestor.agregarMovimiento(movimiento);
        actualizarTabla();
        limpiarFormulario();

        JOptionPane.showMessageDialog(this,
                "Movimiento registrado exitosamente.",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

        tabbedPane.setSelectedIndex(1);
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Movimiento m : gestor.getMovimientos()) {
            modeloTabla.addRow(new Object[]{
                m.getDescripcion(),
                String.format("%.2f", m.getMonto()),
                m.getFecha(),
                m.getTipo(),
                m.getDetalleEspecifico()
            });
        }
    }

    private void limpiarFormulario() {
        txtDescripcion.setText("");
        txtMonto.setText("");
        txtFecha.setText(LocalDate.now().toString());
        cmbTipo.setSelectedIndex(0);
        sliderPrioridad.setValue(3);
        lblPrioridadValor.setText("  Valor: 3");
        ((CardLayout) panelDetalle.getLayout()).show(panelDetalle, "Ingreso");
        txtDescripcion.requestFocus();
    }

    private void cerrarSesion() {
        int resp = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea cerrar sesión?",
                "Cerrar Sesión", JOptionPane.YES_NO_OPTION);
        if (resp == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            this.dispose();
        }
    }

    private static JLabel label(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return lbl;
    }
}
