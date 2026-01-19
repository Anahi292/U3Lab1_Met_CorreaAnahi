package vista;

import controlador.ControladorCancelarCita;
import modelo.Cita;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class VistaCancelarCita extends JFrame {
    private ControladorCancelarCita controlador;
    private JTable tablaCitas;
    private DefaultTableModel modeloTabla;
    private JButton btnCancelar, btnActualizar;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    public VistaCancelarCita() {
        configurarVentana();
        inicializarComponentes();
    }
    
    private void configurarVentana() {
        setTitle("🚫 Cancelar Citas - Sistema de Gestión");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 246, 250));
    }
    
    private void inicializarComponentes() {
        // Panel superior
        JPanel panelTitulo = crearPanelTitulo();
        add(panelTitulo, BorderLayout.NORTH);
        
        // Panel central con tabla
        JPanel panelTabla = crearPanelTabla();
        add(panelTabla, BorderLayout.CENTER);
        
        // Panel inferior con botones
        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private JPanel crearPanelTitulo() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(231, 76, 60));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel lblTitulo = new JLabel("Mis Citas Agendadas");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        
        JLabel lblSubtitulo = new JLabel("Seleccione una cita para cancelar");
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
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new EmptyBorder(20, 20, 20, 20),
            new LineBorder(new Color(189, 195, 199), 1, true)
        ));
        
        // Crear modelo de tabla
        String[] columnas = {"ID", "Nombre", "Email", "Fecha y Hora", "Estado"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaCitas = new JTable(modeloTabla);
        tablaCitas.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tablaCitas.setRowHeight(35);
        tablaCitas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaCitas.getTableHeader().setBackground(new Color(52, 73, 94));
        tablaCitas.getTableHeader().setForeground(Color.WHITE);
        tablaCitas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaCitas.setSelectionBackground(new Color(155, 89, 182));
        tablaCitas.setSelectionForeground(Color.WHITE);
        
        // Ajustar anchos de columnas
        tablaCitas.getColumnModel().getColumn(0).setPreferredWidth(60);
        tablaCitas.getColumnModel().getColumn(1).setPreferredWidth(150);
        tablaCitas.getColumnModel().getColumn(2).setPreferredWidth(200);
        tablaCitas.getColumnModel().getColumn(3).setPreferredWidth(150);
        tablaCitas.getColumnModel().getColumn(4).setPreferredWidth(100);
        
        // Render personalizado para estado
        tablaCitas.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String estado = value.toString();
                if (!isSelected) {
                    if (estado.equals("Confirmada")) {
                        c.setBackground(new Color(46, 204, 113));
                        c.setForeground(Color.WHITE);
                    } else if (estado.equals("Cancelada")) {
                        c.setBackground(new Color(231, 76, 60));
                        c.setForeground(Color.WHITE);
                    }
                }
                ((JLabel) c).setHorizontalAlignment(CENTER);
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tablaCitas);
        scrollPane.setBorder(new LineBorder(new Color(189, 195, 199), 1));
        
        // Etiqueta informativa
        JLabel lblInfo = new JLabel("💡 Solo puede cancelar citas confirmadas");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblInfo.setForeground(new Color(127, 140, 141));
        lblInfo.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(lblInfo, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panel.setBackground(new Color(245, 246, 250));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        btnActualizar = crearBoton("🔄 Actualizar Lista", new Color(52, 152, 219));
        btnActualizar.addActionListener(e -> controlador.actualizarListaCitas());
        
        btnCancelar = crearBoton("🚫 Cancelar Cita Seleccionada", new Color(231, 76, 60));
        btnCancelar.addActionListener(e -> cancelarCitaSeleccionada());
        
        panel.add(btnActualizar);
        panel.add(btnCancelar);
        
        return panel;
    }
    
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(240, 45));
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
    
    private void cancelarCitaSeleccionada() {
        int filaSeleccionada = tablaCitas.getSelectedRow();
        if (filaSeleccionada == -1) {
            mostrarError("❌ Debe seleccionar una cita de la tabla");
            return;
        }
        
        String estado = modeloTabla.getValueAt(filaSeleccionada, 4).toString();
        if (!estado.equals("Confirmada")) {
            mostrarError("❌ Solo puede cancelar citas confirmadas");
            return;
        }
        
        int idCita = Integer.parseInt(modeloTabla.getValueAt(filaSeleccionada, 0).toString());
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro que desea cancelar esta cita?\n\n" +
            "Esta acción no se puede deshacer.",
            "Confirmar Cancelación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            controlador.cancelarCita(idCita);
        }
    }
    
    public void setControlador(ControladorCancelarCita controlador) {
        this.controlador = controlador;
    }
    
    public void actualizarTabla(List<Cita> citas) {
        modeloTabla.setRowCount(0);
        for (Cita cita : citas) {
            modeloTabla.addRow(new Object[]{
                cita.getId(),
                cita.getNombreUsuario(),
                cita.getEmail(),
                cita.getFechaHora().format(formatter),
                cita.getEstado()
            });
        }
    }
    
    public void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}