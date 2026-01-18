package ar.com.mariano.cutsTurn;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Peluquero extends Individuo {
    
    // Atributos específicos
    private String especialidad;
    private LocalDateTime horarioTrabajo; // Representa el inicio de su jornada
    private List<LocalDateTime> turnosAsignados;
    private int duracionJornadaHoras = 8; // Jornada laboral por defecto
    
    // Constructor
    public Peluquero(int id, String nombre, String apellido, String especialidad, LocalDateTime horarioTrabajo) {
        super(id, nombre, apellido);
        this.especialidad = especialidad;
        this.horarioTrabajo = horarioTrabajo;
        this.turnosAsignados = new ArrayList<>();
    }
    
    // Método para ver disponibilidad
    public List<LocalDateTime> verDisponibilidad() {
        List<LocalDateTime> horariosDisponibles = new ArrayList<>();
        LocalDateTime inicioJornada = horarioTrabajo;
        
        // Generar horarios disponibles cada 30 minutos durante la jornada
        for (int i = 0; i < duracionJornadaHoras * 2; i++) {
            LocalDateTime horario = inicioJornada.plusMinutes(30 * i);
            
            // Verificar si el horario no está ocupado
            if (!estaHorarioOcupado(horario)) {
                horariosDisponibles.add(horario);
            }
        }
        
        return horariosDisponibles;
    }
    
    // Método para asignar un turno
    public boolean asignarTurno(LocalDateTime fechaHoraTurno) {
        // Validar que el turno esté dentro del horario laboral
        if (!estaDentroHorarioLaboral(fechaHoraTurno)) {
            System.out.println("El horario seleccionado está fuera del horario laboral");
            return false;
        }
        
        // Validar que el horario no esté ocupado
        if (estaHorarioOcupado(fechaHoraTurno)) {
            System.out.println("El horario seleccionado ya está ocupado");
            return false;
        }
        
        // Validar que sea un horario válido (múltiplo de 30 minutos)
        if (!esHorarioValido(fechaHoraTurno)) {
            System.out.println("Los turnos solo se asignan en intervalos de 30 minutos");
            return false;
        }
        
        // Asignar el turno
        turnosAsignados.add(fechaHoraTurno);
        System.out.println("Turno asignado exitosamente a " + nombre + " " + apellido);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Fecha y hora: " + fechaHoraTurno);
        return true;
    }
    
    // Método sobrecargado para asignar turno con cliente específico
     boolean asignarTurno(LocalDateTime fechaHoraTurno, Cliente cliente) {
        if (asignarTurno(fechaHoraTurno)) {
            System.out.println("Cliente asignado: " + cliente.getNombre() + " " + cliente.getApellido());
            // Aquí se podrpublicía crear un objeto Turno y agregarlo al historial del cliente
            return true;
        }
        return false;
    }
    
    // Método para cancelar un turno asignado
    public boolean cancelarTurno(LocalDateTime fechaHoraTurno) {
        if (turnosAsignados.remove(fechaHoraTurno)) {
            System.out.println("Turno cancelado exitosamente");
            return true;
        }
        System.out.println("No se encontró el turno especificado");
        return false;
    }
    
    // Método para verificar si un horario está ocupado
    private boolean estaHorarioOcupado(LocalDateTime horario) {
        for (LocalDateTime turno : turnosAsignados) {
            // Considerar que cada turno ocupa 30 minutos
            if (horario.equals(turno) || 
                (horario.isAfter(turno) && horario.isBefore(turno.plusMinutes(30)))) {
                return true;
            }
        }
        return false;
    }
    
    // Método para verificar si está dentro del horario laboral
    private boolean estaDentroHorarioLaboral(LocalDateTime horario) {
        LocalDateTime inicioJornada = horarioTrabajo;
        LocalDateTime finJornada = inicioJornada.plusHours(duracionJornadaHoras);
        
        // Comparar solo la fecha
        boolean mismaFecha = horario.toLocalDate().equals(inicioJornada.toLocalDate());
        
        // Verificar que esté dentro del rango horario
        boolean dentroHorario = !horario.isBefore(inicioJornada) && 
                               !horario.isAfter(finJornada.minusMinutes(30));
        
        return mismaFecha && dentroHorario;
    }
    
    // Método para verificar si es un horario válido (múltiplo de 30 minutos)
    private boolean esHorarioValido(LocalDateTime horario) {
        return horario.getMinute() % 30 == 0;
    }
    
    // Método para obtener los turnos asignados del día
    public List<LocalDateTime> getTurnosDelDia() {
        List<LocalDateTime> turnosDelDia = new ArrayList<>();
        LocalDateTime hoy = LocalDateTime.now().toLocalDate().atStartOfDay();
        
        for (LocalDateTime turno : turnosAsignados) {
            if (turno.toLocalDate().equals(hoy.toLocalDate())) {
                turnosDelDia.add(turno);
            }
        }
        return turnosDelDia;
    }
    
    // Implementación del método abstracto de Individuo
    @Override
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL PELUQUERO ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Horario de trabajo: " + horarioTrabajo.toLocalTime());
        System.out.println("Turnos asignados hoy: " + getTurnosDelDia().size());
        System.out.println("Total turnos asignados: " + turnosAsignados.size());
    }
    
    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public LocalDateTime getHorarioTrabajo() {
        return horarioTrabajo;
    }
    
    public void setHorarioTrabajo(LocalDateTime horarioTrabajo) {
        this.horarioTrabajo = horarioTrabajo;
    }
    
    public List<LocalDateTime> getTurnosAsignados() {
        return new ArrayList<>(turnosAsignados); // Retorna copia para protección
    }
    
    public int getDuracionJornadaHoras() {
        return duracionJornadaHoras;
    }
    
    public void setDuracionJornadaHoras(int duracionJornadaHoras) {
        this.duracionJornadaHoras = duracionJornadaHoras;
    }
    
    // Método toString mejorado
    @Override
    public String toString() {
        return super.toString() + 
               ", Especialidad: " + especialidad + 
               ", Horario: " + horarioTrabajo.toLocalTime() + 
               ", Turnos Asignados: " + turnosAsignados.size();
    }
}