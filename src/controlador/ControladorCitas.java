package controlador;

import modelo.*;
import vista.VistaAgendarCita;
import java.time.LocalDateTime;

public class ControladorCitas {
    private GestorCitas modelo;
    private VistaAgendarCita vista;
    
    public ControladorCitas(GestorCitas modelo, VistaAgendarCita vista) {
        this.modelo = modelo;
        this.vista = vista;
        vista.setControlador(this);
    }
    
    public void iniciar() {
        actualizarHorariosDisponibles();
        vista.setVisible(true);
    }
    
    public void actualizarHorariosDisponibles() {
        vista.actualizarComboHorarios(modelo.getHorariosDisponibles());
    }
    
    public void agendarCita(String nombre, String email, String telefono, LocalDateTime fechaHora) {
        if (nombre.trim().isEmpty() || email.trim().isEmpty() || telefono.trim().isEmpty()) {
            vista.mostrarError("❌ Todos los campos son obligatorios");
            return;
        }
        
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            vista.mostrarError("❌ Formato de email inválido");
            return;
        }
        
        if (modelo.agendarCita(nombre, email, telefono, fechaHora)) {
            int ref = modelo.getCitas().size() + 999;
            vista.mostrarExito("✅ ¡Cita agendada exitosamente!\n\nNúmero de referencia: #" + ref);
            actualizarHorariosDisponibles();
            vista.limpiarFormulario();
        } else {
            vista.mostrarError("❌ El horario seleccionado ya no está disponible");
        }
    }
}