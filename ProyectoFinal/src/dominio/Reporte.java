package dominio;

public class Reporte {

    private static final int CAPACIDAD = 100;

    private String   tipo;
    private Acceso[] accesos;
    private int      totalAccesos;

    public Reporte(String tipo) {
        this.tipo         = tipo;
        this.accesos      = new Acceso[CAPACIDAD];
        this.totalAccesos = 0;
    }

    public boolean agregarAcceso(Acceso acceso) {
        if (acceso == null || totalAccesos >= CAPACIDAD) {
            return false;
        }
        accesos[totalAccesos] = acceso;
        totalAccesos++;
        return true;
    }

    public int    getTotalAccesos() { return totalAccesos; }
    public String getTipo()         { return tipo; }

    public Acceso getAcceso(int indice) {
        if (indice < 0 || indice >= totalAccesos) return null;
        return accesos[indice];
    }

    @Override
    public String toString() {
        return "Reporte[tipo=" + tipo + ", accesos=" + totalAccesos + "]";
    }
}