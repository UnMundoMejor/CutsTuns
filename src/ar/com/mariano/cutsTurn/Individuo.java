package ar.com.mariano.cutsTurn;

public abstract class Individuo {
	
	
    protected int id;
    protected String nombre;
    protected String apellido;
    
    // Constructor
    public Individuo(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }
    // Métodos getters y setters...
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
	
}
