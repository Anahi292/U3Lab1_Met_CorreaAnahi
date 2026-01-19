package ejecutable;

import javax.swing.SwingUtilities;

import controlador.ControladorCancelarCita;
import vista.VistaCancelarCita;

public class MainCancelarCita {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            modelo.GestorCitas modelo = new modelo.GestorCitas();
            // Agregar algunas citas de prueba
            modelo.agendarCita("Juan Pérez", "juan@email.com", "0991234567",
                modelo.getHorariosDisponibles().get(0));
            modelo.agendarCita("María García", "maria@email.com", "0987654321",
                modelo.getHorariosDisponibles().get(1));
            
            VistaCancelarCita vista = new VistaCancelarCita();
            ControladorCancelarCita controlador = new ControladorCancelarCita(modelo, vista);
            controlador.iniciar();
        });
    }
}