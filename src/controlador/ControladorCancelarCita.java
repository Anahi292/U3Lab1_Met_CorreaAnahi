package controlador;

import modelo.GestorCitas;
import vista.VistaCancelarCita;

public class ControladorCancelarCita {
    private GestorCitas modelo;
    private VistaCancelarCita vista;
    
    public ControladorCancelarCita(GestorCitas modelo, VistaCancelarCita vista) {
        this.modelo = modelo;
        this.vista = vista;
        vista.setControlador(this);
    }
    
    public void iniciar() {
        actualizarListaCitas();
        vista.setVisible(true);
    }
    
    public void actualizarListaCitas() {
        vista.actualizarTabla(modelo.getCitas());
    }
    
    public void cancelarCita(int idCita) {
        if (modelo.cancelarCita(idCita)) {
            vista.mostrarExito("✅ Cita cancelada exitosamente\n\nSe ha enviado email de confirmación");
            actualizarListaCitas();
        } else {
            vista.mostrarError("❌ No se pudo cancelar la cita\n\nIntente nuevamente");
        }
    }
}