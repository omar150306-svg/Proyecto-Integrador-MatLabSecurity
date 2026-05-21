package presentacion;

import java.util.Scanner;

public class MatLabSecurity {

    static Scanner scanner = new Scanner(System.in);

    private static final String CONTRASENA_CORRECTA = "6486";
    private static final int    MAX_INTENTOS        = 3;

    public static void main(String[] args) {
        if (validarAcceso()) {
            MenuPrincipal.mostrar();
        } else {
            System.out.println("[INFO] Acceso denegado. Cerrando sistema...");
        }
    }

    public static boolean validarAcceso() {
        int intentos = 0;
        limpiarPantalla();
        System.out.println("══════════════════════════════════════════════════════════════");
        System.out.println(" Sistema de Control de Acceso al Laboratorio");
        System.out.println(" Autenticación Requerida");
        System.out.println("══════════════════════════════════════════════════════════════");

        while (intentos < MAX_INTENTOS) {
            int intentosRestantes = MAX_INTENTOS - intentos;
            System.out.println("\n Intentos restantes: " + intentosRestantes);
            System.out.print(" Ingrese la contraseña: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equals(CONTRASENA_CORRECTA)) {
                limpiarPantalla();
                System.out.println("══════════════════════════════════════════════════════════════");
                System.out.println(" [OK] Acceso concedido. Bienvenido al sistema.");
                System.out.println("══════════════════════════════════════════════════════════════");
                pausa();
                return true;
            } else {
                intentos++;
                if (intentos < MAX_INTENTOS) {
                    System.out.println(" [ERROR] Contraseña incorrecta. Intente de nuevo.");
                }
            }
        }

        limpiarPantalla();
        System.out.println("══════════════════════════════════════════════════════════════");
        System.out.println(" [BLOQUEADO] Número máximo de intentos alcanzado.");
        System.out.println(" El sistema se cerrará por seguridad.");
        System.out.println("══════════════════════════════════════════════════════════════");
        pausa();
        return false;
    }

    public static void limpiarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    public static void pausa() {
        System.out.println("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
}