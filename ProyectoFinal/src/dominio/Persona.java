package dominio;

/**
 * Clase base abstracta que representa a una persona en el sistema.
 * Contiene atributos comunes a todos los tipos de personas.
 */
public abstract class Persona {

    protected int id;
    protected String nombre;

    public Persona() {
        this.id = 0;
        this.nombre = "";
    }

    public Persona(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Método abstracto que debe ser implementado por todas las subclases.
     * Define el comportamiento específico de validación para cada tipo de persona.
     */
    public abstract boolean esValido();

    /**
     * Método de presentación que cada subclase personalizará según sus atributos.
     */
    @Override
    public abstract String toString();
}