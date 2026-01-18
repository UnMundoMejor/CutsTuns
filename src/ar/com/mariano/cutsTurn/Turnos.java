package ar.com.mariano.cutsTurn;

import java.time.LocalDateTime;

public class Turnos {
    
    // Atributos
    private int idTurno;
    private LocalDateTime fechaHora;
    private boolean confirmado;
    
    // Constructor
    public Turnos(int idTurno, LocalDateTime fechaHora) {
        this.idTurno = idTurno;
        this.fechaHora = fechaHora;
        this.confirmado = false; // Por defecto no confirmado
    }
    
    // Método para crear un turno (simulación)
    public boolean crearTurno() {
        System.out.println("Creando turno con ID: " + idTurno);
        System.out.println("Fecha y hora: " + fechaHora);
        // En una aplicación real, aquí se guardaría en la base de datos
        // Simulamos que siempre se crea exitosamente
        return true;
    }
    
    // Método para cancelar un turno
    public boolean cancelarTurno() {
        if (this.confirmado) {
            System.out.println("No se puede cancelar un turno confirmado. ID: " + idTurno);
            return false;
        }
        
        System.out.println("Turno cancelado exitosamente. ID: " + idTurno);
        // En una aplicación real, aquí se actualizaría el estado en la base de datos
        return true;
    }
    
    // Método para confirmar un turno
    public boolean confirmarTurno() {
        if (this.confirmado) {
            System.out.println("El turno ya estaba confirmado. ID: " + idTurno);
            return false;
        }
        
        // Verificar si la fecha del turno es futura
        if (fechaHora.isBefore(LocalDateTime.now())) {
            System.out.println("No se puede confirmar un turno con fecha pasada. ID: " + idTurno);
            return false;
        }
        
        this.confirmado = true;
        System.out.println("Turno confirmado exitosamente. ID: " + idTurno);
        // En una aplicación real, aquí se actualizaría el estado en la base de datos
        return true;
    }
    
    // Método para reprogramar un turno
    public boolean reprogramarTurno(LocalDateTime nuevaFechaHora) {
        if (this.confirmado) {
            System.out.println("No se puede reprogramar un turno confirmado. ID: " + idTurno);
            return false;
        }
        
        this.fechaHora = nuevaFechaHora;
        System.out.println("Turno reprogramado. Nuevo horario: " + nuevaFechaHora);
        return true;
    }
    
    // Getters y Setters
    public int getIdTurno() {
        return idTurno;
    }
    
    public void setIdTurno(int idTurno) {
        this.idTurno = idTurno;
    }
    
    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
    
    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
    
    public boolean isConfirmado() {
        return confirmado;
    }
    
    public void setConfirmado(boolean confirmado) {
        this.confirmado = confirmado;
    }
    
    // Método para verificar si el turno es hoy
    public boolean esHoy() {
        return fechaHora.toLocalDate().equals(LocalDateTime.now().toLocalDate());
    }
    
    // Método para verificar si el turno es en el futuro
    public boolean esFuturo() {
        return fechaHora.isAfter(LocalDateTime.now());
    }
    
    // Método toString para representación en texto
    @Override
    public String toString() {
        String estado = confirmado ? "CONFIRMADO" : "PENDIENTE";
        return "Turno ID: " + idTurno + 
               ", Fecha y Hora: " + fechaHora + 
               ", Estado: " + estado;
    }
}