package view;

import core.GestorFinanzas;
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    private static final String USUARIO_VALIDO = "admin";
    private static final String PASSWORD_VALIDA = "1234";

    public LoginFrame() {
        initComponents();
    }

    private void initComponents() {
        setTitle("MyWallet - Iniciar Sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // ── Header ──
        JPanel panelHeader = new JPanel();
        panelHeader.setBackground(new Color(26, 188, 156));
        panelHeader.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        JPanel panelTitulos = new JPanel();
        panelTitulos.setOpaque(false);
        panelTitulos.setLayout(new BoxLayout(panelTitulos, BoxLayout.Y_AXIS));
        JLabel lblTitulo = new JLabel("MyWallet");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel lblSubtitulo = new JLabel("Gestión de Finanzas Personales");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(210, 255, 245));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelTitulos.add(lblTitulo);
        panelTitulos.add(Box.createVerticalStrut(4));
        panelTitulos.add(lblSubtitulo);
        panelHeader.add(panelTitulos);

        // ── Formulario ──
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblLogin = new JLabel("Iniciar Sesión");
        lblLogin.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblLogin.setForeground(new Color(45, 62, 80));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelForm.add(lblLogin, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panelForm.add(new JLabel("Usuario:"), gbc);
        txtUsuario = new JTextField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        panelForm.add(txtUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panelForm.add(new JLabel("Contraseña:"), gbc);
        txtContrasena = new JPasswordField(15);
        gbc.gridx = 1; gbc.weightx = 1;
        panelForm.add(txtContrasena, gbc);

        JLabel lblHint = new JLabel("Usuario: admin  |  Contraseña: 1234");
        lblHint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        lblHint.setForeground(Color.GRAY);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panelForm.add(lblHint, gbc);

        // ── Botones ──
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        panelBotones.setOpaque(false);
        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.setBackground(new Color(26, 188, 156));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFocusPainted(false);
        panelBotones.add(btnIngresar);
        panelBotones.add(btnCancelar);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelForm.add(panelBotones, gbc);

        panelPrincipal.add(panelHeader, BorderLayout.NORTH);
        panelPrincipal.add(panelForm, BorderLayout.CENTER);
        add(panelPrincipal);

        // ── Eventos ──
        btnIngresar.addActionListener(e -> validarLogin());
        btnCancelar.addActionListener(e -> System.exit(0));
        txtContrasena.addActionListener(e -> validarLogin());
        txtUsuario.addActionListener(e -> txtContrasena.requestFocus());

        pack();
        setLocationRelativeTo(null);
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor complete todos los campos.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (usuario.equals(USUARIO_VALIDO) && contrasena.equals(PASSWORD_VALIDA)) {
            GestorFinanzas gestor = new GestorFinanzas();
            VentanaPrincipal ventana = new VentanaPrincipal(gestor);
            ventana.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Usuario o contraseña incorrectos.",
                    "Error de autenticación", JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
            txtContrasena.requestFocus();
        }
    }
}
