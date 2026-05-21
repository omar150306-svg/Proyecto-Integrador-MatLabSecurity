package dominio;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Acceso {

    public static final String ENTRADA = "ENTRADA";
    public static final String SALIDA  = "SALIDA";

    private int           id;
    private int           idUsuario;
    private String        tipo;
    private LocalDateTime fecha;

    public Acceso() {}

    public Acceso(int id, int idUsuario, String tipo, LocalDateTime fecha) {
        this.id        = id;
        this.idUsuario = idUsuario;
        this.tipo      = tipo;
        this.fecha     = fecha;
    }

    public int           getId()        { return id; }
    public int           getIdUsuario() { return idUsuario; }
    public String        getTipo()      { return tipo; }
    public LocalDateTime getFecha()     { return fecha; }

    public void setId(int id)                  { this.id = id; }
    public void setIdUsuario(int idUsuario)    { this.idUsuario = idUsuario; }
    public void setTipo(String tipo)           { this.tipo = tipo; }
    public void setFecha(LocalDateTime fecha)  { this.fecha = fecha; }

/**
     * Versión 1: Obtiene la descripción del acceso en formato simple.
     * Solo datos esenciales: usuario, tipo, fecha.
     */
    public String obtenerInfo() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Usuario: " + idUsuario + " | Tipo: " + tipo + " | Fecha: " + 
               (fecha != null ? fecha.format(fmt) : "N/A");
    }

    /**
     * Versión 2: Obtiene la descripción con parámetro de formato de fecha.
     * Permite personalizar cómo se muestra la fecha según el contexto.
     */
    public String obtenerInfo(String patronFecha) {
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern(patronFecha);
            return "Usuario: " + idUsuario + " | Tipo: " + tipo + " | Fecha: " + 
                   (fecha != null ? fecha.format(fmt) : "N/A");
        } catch (IllegalArgumentException e) {
            return obtenerInfo(); // Regresa al formato estandar si existe algun error
        }
    }

    /**
     * Versión 3: Obtiene la descripción con separador personalizado.
     * Útil para generar reportes en diferentes formatos (CSV, TAB, etc).
     */
    public String obtenerInfo(String separador, boolean incluirId) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        if (incluirId) {
            return id + separador + idUsuario + separador + tipo + separador + 
                   (fecha != null ? fecha.format(fmt) : "N/A");
        } else {
            return idUsuario + separador + tipo + separador + 
                   (fecha != null ? fecha.format(fmt) : "N/A");
        }
    }

    public boolean esValido() {
        return ENTRADA.equals(tipo) || SALIDA.equals(tipo);
    }


    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Acceso[id=" + id
                + ", usuario=" + idUsuario
                + ", tipo=" + tipo
                + ", fecha=" + (fecha != null ? fecha.format(fmt) : "N/A") + "]";
    }
}