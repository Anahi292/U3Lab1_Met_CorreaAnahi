package ejecutable;

import javax.swing.SwingUtilities;

import controlador.ControladorHorarios;
import vista.VistaGestionHorarios;

public class MainGestionHorarios {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            modelo.GestorHorarios modelo = new modelo.GestorHorarios();
            VistaGestionHorarios vista = new VistaGestionHorarios();
            ControladorHorarios controlador = new ControladorHorarios(modelo, vista);
            controlador.iniciar();
        });
    }
}