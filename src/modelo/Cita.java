package modelo;

import java.time.LocalDateTime;

public class Cita {
	 private int id;
	    private String nombreUsuario;
	    private String email;
	    private String telefono;
	    private LocalDateTime fechaHora;
	    private String estado;
	    private static int contador = 1000;
	    
	    public Cita(String nombreUsuario, String email, String telefono, LocalDateTime fechaHora) {
	        this.id = contador++;
	        this.nombreUsuario = nombreUsuario;
	        this.email = email;
	        this.telefono = telefono;
	        this.fechaHora = fechaHora;
	        this.estado = "Confirmada";
	    }
	    
	    // GETTERS
	    public int getId() { 
	        return id; 
	    }
	    
	    public String getNombreUsuario() { 
	        return nombreUsuario; 
	    }
	    
	    public String getEmail() { 
	        return email; 
	    }
	    
	    public String getTelefono() { 
	        return telefono; 
	    }
	    
	    public LocalDateTime getFechaHora() { 
	        return fechaHora; 
	    }
	    
	    public String getEstado() { 
	        return estado; 
	    }
	    
	    // SETTER
	    public void setEstado(String estado) { 
	        this.estado = estado; 
	    }
	    
	    @Override
	    public String toString() {
	        return "Cita #" + id + " - " + nombreUsuario + " - " + fechaHora;
	    }
	}