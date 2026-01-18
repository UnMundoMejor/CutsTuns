package ar.com.mariano.cutsTurn;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Cliente extends Individuo {
    
    // Atributos específicos de Cliente
    private String telefono;
    private String email;
    private Date fechaInscripcion;
    private List<Turnos> historialTurnos;
    private static int contadorClientes = 0;
    
    // Constructor
    public Cliente(String nombre, String apellido, String telefono, String email) {
        super(++contadorClientes, nombre, apellido);
        this.telefono = telefono;
        this.email = email;
        this.fechaInscripcion = new Date(); // Fecha actual
        this.historialTurnos = new ArrayList<>();
    }
    
    // Constructor con fecha específica
    public Cliente(int id, String nombre, String apellido, String telefono, String email, Date fechaInscripcion) {
        super(id, nombre, apellido);
        this.telefono = telefono;
        this.email = email;
        this.fechaInscripcion = fechaInscripcion;
        this.historialTurnos = new ArrayList<>();
        // Actualizar contador si el ID es mayor
        if (id > contadorClientes) {
            contadorClientes = id;
        }
    }
    
    // Implementación del método abstracto
    @Override
    public void mostrarInformacion() {
        System.out.println("=== INFORMACIÓN DEL CLIENTE ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Email: " + email);
        System.out.println("Fecha de Inscripción: " + fechaInscripcion);
        System.out.println("Total Turnos: " + historialTurnos.size());
    }
    
    // Método para registrar al cliente (simulación)
    public void registrar() {
        System.out.println("Cliente " + nombre + " " + apellido + " registrado exitosamente.");
        System.out.println("ID de cliente asignado: " + id);
        // En una aplicación real, aquí se guardaría en una base de datos
    }
    
    // Método para actualizar datos
    public void actualizarDatos() {
        // En una aplicación real, este método recibiría parámetros o mostraría un menú
        System.out.println("Actualizando datos del cliente ID: " + id);
        // Lógica para actualizar los datos
    }
    
    // Método sobrecargado para actualizar datos específicos
    public void actualizarDatos(String nuevoTelefono, String nuevoEmail) {
        this.telefono = nuevoTelefono;
        this.email = nuevoEmail;
        System.out.println("Datos actualizados para cliente ID: " + id);
        System.out.println("Nuevo teléfono: " + nuevoTelefono);
        System.out.println("Nuevo email: " + nuevoEmail);
    }
    
    // Método para consultar historial de turnos
    public List<Turnos> consultarHistorial() {
        System.out.println("Consultando historial de turnos para: " + nombre + " " + apellido);
        return new ArrayList<>(historialTurnos); // Retorna una copia para proteger la lista original
    }
    
    // Método adicional para agregar un turno al historial
    public void agregarTurno(Turnos turno) {
        historialTurnos.add(turno);
        System.out.println("Turno agregado al historial del cliente.");
    }
    
    // Método adicional para obtener turnos por estado
    public List<Turnos> consultarTurnosPorEstado(String estado) {
        List<Turnos> turnosFiltrados = new ArrayList<>();
        for (Turnos turno : historialTurnos) {
            if (turno.getEstado().equalsIgnoreCase(estado)) {
                turnosFiltrados.add(turno);
            }
        }
        return turnosFiltrados;
    }

}
