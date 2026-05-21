package dominio;


 //Extiende de Persona e implementa métodos sobrecargados para mayor flexibilidad.
 
public class Usuario extends Persona {

    private String estado;

    public Usuario() {
        super();
        this.estado = "ACTIVO";
    }

    public Usuario(int id, String nombre, String estado) {
        super(id, nombre);
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado != null && !estado.isEmpty()) {
            this.estado = estado;
        }
    }

    /**
     * Solo retorna id y nombre.
     * Útil para listados rápidos o búsquedas sin detalles.
     */
    public String obtenerDescripcion() {
        return "ID: " + id + " | Nombre: " + nombre;
    }

    /**
     * Si incluirEstado es true, incluye el estado actual del usuario.
     * Permite decidir si mostrar estado sin crear nuevos métodos.
     */
    public String obtenerDescripcion(boolean incluirEstado) {
        if (incluirEstado) {
            return "ID: " + id + " | Nombre: " + nombre + " | Estado: " + estado;
        } else {
            return "ID: " + id + " | Nombre: " + nombre;
        }
    }

    /**
     * Recibe un separador como parámetro para adaptar el formato.
     * Permite diferentes delimitadores según la necesidad (CSV, TAB, etc).
     */
    public String obtenerDescripcion(String separador) {
        return id + separador + nombre + separador + estado;
    }

    /**
     * Recibe formato booleano Y separador personalizado.
     * Máxima flexibilidad: puede incluir/excluir campo y cambiar separador.
     */
    public String obtenerDescripcion(boolean incluirEstado, String separador) {
        if (incluirEstado) {
            return id + separador + nombre + separador + estado;
        } else {
            return id + separador + nombre;
        }
    }

    /**
     * Valida que el usuario tenga un nombre válido.
     * Sobrescribe el método abstracto en Persona de acuerdo a lo que requiera Usuario.
     * En Usuario, validamos que el nombre no sea nulo ni vacío.
     */
    @Override
    public boolean esValido() {
        return nombre != null && !nombre.trim().isEmpty();
    }

    /**
     * Sobrecarga de esValido() con parámetro booleano.
     * Si validacionCompleta es true, también verifica que el estado sea válido.
     */
    public boolean esValido(boolean validacionCompleta) {
        if (!esValido()) {
            return false;
        }
        
        if (validacionCompleta) {
            return estado != null && !estado.isEmpty() && 
                   (estado.equals("ACTIVO") || estado.equals("INACTIVO"));
        }
        return true;
    }

    /**
     * Representación estándar del usuario.
     * Sobrescribe toString() de Persona.
     */
    @Override
    public String toString() {
        return "Usuario[id=" + id + ", nombre=" + nombre + ", estado=" + estado + "]";
    }
    }