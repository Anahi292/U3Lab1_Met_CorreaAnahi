package vista;

import controlador.ControladorCitas;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class VistaAgendarCita extends JFrame {
    private ControladorCitas controlador;
    private JTextField txtNombre, txtEmail, txtTelefono;
    private JComboBox<String> comboHorarios;
    private JButton btnAgendar, btnActualizar;
    private List<LocalDateTime> horariosActuales;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    public VistaAgendarCita() {
        configurarVentana();
        inicializarComponentes();
    }
    
    private void configurarVentana() {
        setTitle("🗓️ Sistema de Gestión de Citas");
        setSize(650, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(240, 242, 245));
    }
    
    private void inicializarComponentes() {
        // Panel superior con título
        JPanel panelTitulo = crearPanelTitulo();
        add(panelTitulo, BorderLayout.NORTH);
        
        // Panel central con formulario
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.CENTER);
        
        // Panel inferior con botones
        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private JPanel crearPanelTitulo() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(41, 128, 185));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel lblTitulo = new JLabel("Agendar Nueva Cita");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        
        JLabel lblSubtitulo = new JLabel("Complete el formulario para reservar su cita");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(236, 240, 241));
        
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(5));
        panel.add(lblSubtitulo);
        
        return panel;
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new EmptyBorder(25, 25, 25, 25),
            new LineBorder(new Color(189, 195, 199), 1, true)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(crearLabel("👤 Nombre Completo:"), gbc);
        gbc.gridx = 1;
        txtNombre = crearTextField();
        panel.add(txtNombre, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("📧 Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = crearTextField();
        panel.add(txtEmail, gbc);
        
        // Teléfono
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("📱 Teléfono:"), gbc);
        gbc.gridx = 1;
        txtTelefono = crearTextField();
        panel.add(txtTelefono, gbc);
        
        // Horario
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(crearLabel("🕒 Horario Disponible:"), gbc);
        gbc.gridx = 1;
        comboHorarios = new JComboBox<>();
        comboHorarios.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboHorarios.setPreferredSize(new Dimension(300, 35));
        panel.add(comboHorarios, gbc);
        
        return panel;
    }
    
    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(52, 73, 94));
        return label;
    }
    
    private JTextField crearTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1, true),
            new EmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panel.setBackground(new Color(240, 242, 245));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        btnActualizar = crearBoton("🔄 Actualizar Horarios", new Color(52, 152, 219));
        btnActualizar.addActionListener(e -> controlador.actualizarHorariosDisponibles());
        
        btnAgendar = crearBoton("✅ Agendar Cita", new Color(46, 204, 113));
        btnAgendar.addActionListener(e -> agendarCita());
        
        panel.add(btnActualizar);
        panel.add(btnAgendar);
        
        return panel;
    }
    
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }
    
    private void agendarCita() {
        if (comboHorarios.getSelectedIndex() == -1) {
            mostrarError("❌ Debe seleccionar un horario");
            return;
        }
        
        LocalDateTime horarioSeleccionado = horariosActuales.get(comboHorarios.getSelectedIndex());
        controlador.agendarCita(
            txtNombre.getText(),
            txtEmail.getText(),
            txtTelefono.getText(),
            horarioSeleccionado
        );
    }
    
    public void setControlador(ControladorCitas controlador) {
        this.controlador = controlador;
    }
    
    public void actualizarComboHorarios(List<LocalDateTime> horarios) {
        this.horariosActuales = horarios;
        comboHorarios.removeAllItems();
        for (LocalDateTime horario : horarios) {
            comboHorarios.addItem(horario.format(formatter));
        }
    }
    
    public void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public void limpiarFormulario() {
        txtNombre.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        comboHorarios.setSelectedIndex(-1);
    }
    
    // Método main para ejecutar
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            modelo.GestorCitas modelo = new modelo.GestorCitas();
            VistaAgendarCita vista = new VistaAgendarCita();
            ControladorCitas controlador = new ControladorCitas(modelo, vista);
            controlador.iniciar();
        });
    }
}