package presentacion;

import dominio.Acceso;
import java.time.LocalDateTime;

public class MenuAccesos {

    private static int contadorId = 1;

    public static void mostrar() {
        while (true) {
            MatLabSecurity.limpiarPantalla();
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println(" Menú Principal > Registro de Accesos");
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println("1. Registrar entrada");
            System.out.println("2. Registrar salida");
            System.out.println("0. Regresar");
            System.out.println("──────────────────────────────────────────────────────────────");
            System.out.print("> ");

            String entrada = MatLabSecurity.scanner.nextLine().trim();

            switch (entrada) {
                case "1": registrarMovimiento(Acceso.ENTRADA); break;
                case "2": registrarMovimiento(Acceso.SALIDA);  break;
                case "0": return;
                default:
                    System.out.println("[ERROR] Opción inválida");
                    MatLabSecurity.pausa();
            }
        }
    }

    private static void registrarMovimiento(String tipo) {
        MatLabSecurity.limpiarPantalla();
        System.out.print("ID del usuario: ");
        String idStr = MatLabSecurity.scanner.nextLine().trim();

        try {
            int idUsuario = Integer.parseInt(idStr);
            Acceso acceso = new Acceso(contadorId++, idUsuario, tipo, LocalDateTime.now());

            if (acceso.esValido()) {
                System.out.println("[OK] " + tipo + " registrada: " + acceso);
            } else {
                System.out.println("[ERROR] Tipo de acceso no reconocido");
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] El ID debe ser un número entero");
        }
        MatLabSecurity.pausa();
    }
}
