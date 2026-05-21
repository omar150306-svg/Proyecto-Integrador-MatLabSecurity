package presentacion;

public class MenuPrincipal {

    public static void mostrar() {
        while (true) {
            MatLabSecurity.limpiarPantalla();
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println(" Sistema de Control de Acceso al Laboratorio");
            System.out.println(" Menú Principal");
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println("1. Gestión de usuarios");
            System.out.println("2. Registro de accesos");
            System.out.println("3. Reportes");
            System.out.println("0. Salir");
            System.out.println("──────────────────────────────────────────────────────────────");
            System.out.print("> ");

            String entrada = MatLabSecurity.scanner.nextLine().trim();

            try {
                int opcion = Integer.parseInt(entrada);
                switch (opcion) {
                    case 1:
                        MenuUsuarios.mostrar();
                        break;
                    case 2:
                        MenuAccesos.mostrar();
                        break;
                    case 3:
                        MenuReportes.mostrar();
                        break;
                    case 0:
                        System.out.println("[INFO] Saliendo del sistema...");
                        return;
                    default:
                        System.out.println("[ERROR] Opción fuera de rango");
                        MatLabSecurity.pausa();
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Debe ingresar un valor numérico");
                MatLabSecurity.pausa();
            }
        }
    }
}