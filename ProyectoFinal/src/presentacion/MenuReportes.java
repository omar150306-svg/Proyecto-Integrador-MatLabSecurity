package presentacion;

import dominio.Acceso;
import dominio.Reporte;
import java.time.LocalDateTime;

public class MenuReportes {

    public static void mostrar() {
        while (true) {
            MatLabSecurity.limpiarPantalla();
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println(" Menú Principal > Reportes");
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println("1. Ver historial de accesos");
            System.out.println("0. Regresar");
            System.out.println("──────────────────────────────────────────────────────────────");
            System.out.print("> ");

            String entrada = MatLabSecurity.scanner.nextLine().trim();

            switch (entrada) {
                case "1":
                    mostrarHistorial();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("[ERROR] Opción inválida");
                    MatLabSecurity.pausa();
            }
        }
    }

    private static void mostrarHistorial() {
        MatLabSecurity.limpiarPantalla();
        System.out.println("══════════════════════════════════════════════════════════════");
        System.out.println(" Historial de Accesos");
        System.out.println("══════════════════════════════════════════════════════════════");

        Reporte reporte = new Reporte("HISTORIAL");
        reporte.agregarAcceso(new Acceso(1, 101, Acceso.ENTRADA, LocalDateTime.now().minusHours(3)));
        reporte.agregarAcceso(new Acceso(2, 102, Acceso.ENTRADA, LocalDateTime.now().minusHours(2)));
        reporte.agregarAcceso(new Acceso(3, 101, Acceso.SALIDA,  LocalDateTime.now().minusHours(1)));

        if (reporte.getTotalAccesos() == 0) {
            System.out.println("[INFO] No hay accesos registrados.");
        } else {
            for (int i = 0; i < reporte.getTotalAccesos(); i++) {
                System.out.println("  " + reporte.getAcceso(i));
            }
        }
        MatLabSecurity.pausa();
    }
}