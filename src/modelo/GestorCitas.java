package modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorCitas {
    private List<Cita> citas;
    private List<LocalDateTime> horariosBase;
    
    public GestorCitas() {
        citas = new ArrayList<>();
        horariosBase = new ArrayList<>();
        inicializarHorarios();
    }
    
    private void inicializarHorarios() {
        LocalDateTime base = LocalDateTime.now().plusDays(1)
            .withHour(9).withMinute(0).withSecond(0).withNano(0);
        
        for (int i = 0; i < 12; i++) {
            horariosBase.add(base.plusHours(i));
        }
    }
    
    public List<LocalDateTime> getHorariosDisponibles() {
        List<LocalDateTime> disponibles = new ArrayList<>();
        for (LocalDateTime horario : horariosBase) {
            if (esHorarioDisponible(horario)) {
                disponibles.add(horario);
            }
        }
        return disponibles;
    }
    
    public boolean agendarCita(String nombre, String email, String telefono, LocalDateTime fechaHora) {
        if (esHorarioDisponible(fechaHora)) {
            Cita nuevaCita = new Cita(nombre, email, telefono, fechaHora);
            citas.add(nuevaCita);
            return true;
        }
        return false;
    }
    
    private boolean esHorarioDisponible(LocalDateTime fechaHora) {
        for (Cita cita : citas) {
            if (cita.getFechaHora().equals(fechaHora)) {
                return false;
            }
        }
        return true;
    }
    
    public List<Cita> getCitas() {
        return new ArrayList<>(citas);
    }
    
    // MÉTODO CANCELAR CITA - CORREGIDO
    public boolean cancelarCita(int idCita) {
        for (Cita cita : citas) {
            // Comparación correcta usando equals para String
            if (cita.getId() == idCita && "Confirmada".equals(cita.getEstado())) {
                cita.setEstado("Cancelada");
                return true;
            }
        }
        return false;
    }
}
