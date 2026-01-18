package ar.com.mariano.cutsTurn;
import java.time.LocalDateTime;



import ar.com.mariano.cutsTurn.Individuo;
import ar.com.mariano.cutsTurn.Cliente;
import ar.com.mariano.cutsTurn.Turnos;

public class Main {
	
	    public static void main(String[] args) {
	        // Crear un cliente
	        Cliente cliente1 = new Cliente("Ana", "García", "555-1234", "ana.garcia@email.com");
	        
	        // Registrar al cliente
	        cliente1.registrar();
	        System.out.println();
	        
	        // Mostrar información
	        cliente1.mostrarInformacion();
	        System.out.println();
	        
	        
	        // Agregar turnos al cliente
	        cliente1.agregarTurno(turno1);
	        cliente1.agregarTurno(turno2);
	        
	        // Marcar un turno como completado
	        turno1.setEstado("COMPLETADO");
	        turno1.setNotas("Paciente atendido satisfactoriamente");
	        
	        // Consultar historial
	        List<Turnos> historial = cliente1.consultarHistorial();
	        System.out.println("\n=== HISTORIAL DE TURNOS ===");
	        for (Turnos turno : historial) {
	            System.out.println(turno);
	        }
	        
	        // Consultar turnos por estado
	        List<Turnos> turnosCompletados = cliente1.consultarTurnosPorEstado("COMPLETADO");
	        System.out.println("\n=== TURNOS COMPLETADOS ===");
	        for (Turnos turno : turnosCompletados) {
	            System.out.println(turno);
	        }
	        
	        // Actualizar datos del cliente
	        System.out.println("\n=== ACTUALIZACIÓN DE DATOS ===");
	        cliente1.actualizarDatos("555-5678", "ana.nuevoemail@email.com");
	        
	        // Mostrar información actualizada
	        System.out.println("\n=== INFORMACIÓN ACTUALIZADA ===");
	        System.out.println(cliente1);
	    }
	}

}
