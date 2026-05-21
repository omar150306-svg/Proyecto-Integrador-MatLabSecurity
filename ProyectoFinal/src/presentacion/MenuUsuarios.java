package presentacion;

import dominio.Usuario;

public class MenuUsuarios {

    public static void mostrar() {
        while (true) {
            MatLabSecurity.limpiarPantalla();
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println(" Menú Principal > Gestión de Usuarios");
            System.out.println("══════════════════════════════════════════════════════════════");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Eliminar usuario");
            System.out.println("3. Modificar usuario");
            System.out.println("0. Regresar");
            System.out.println("──────────────────────────────────────────────────────────────");
            System.out.print("> ");

            String entrada = MatLabSecurity.scanner.nextLine().trim();

            try {
                int opcion = Integer.parseInt(entrada);
                switch (opcion) {
                    case 1: registrarUsuario(); break;
                    case 2: eliminarUsuario();  break;
                    case 3: modificarUsuario(); break;
                    case 0: return;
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

    private static void registrarUsuario() {
        MatLabSecurity.limpiarPantalla();
        System.out.print("Nombre del usuario: ");
        String nombre = MatLabSecurity.scanner.nextLine().trim();

        Usuario usuario = new Usuario(0, nombre, "ACTIVO");
        if (usuario.esValido()) {
            System.out.println("[OK] Usuario registrado correctamente: " + usuario.getNombre());
        } else {
            System.out.println("[ERROR] El nombre no puede estar vacío");
        }
        MatLabSecurity.pausa();
    }

    private static void eliminarUsuario() {
        MatLabSecurity.limpiarPantalla();
        System.out.print("ID del usuario a eliminar: ");
        String id = MatLabSecurity.scanner.nextLine().trim();
        System.out.print("¿Está seguro que desea eliminarlo? [S/N]: ");
        String confirmacion = MatLabSecurity.scanner.nextLine().trim().toUpperCase();

        if (confirmacion.equals("S") || confirmacion.equals("SI")) {
            System.out.println("[OK] Usuario con ID " + id + " eliminado");
        } else {
            System.out.println("[INFO] Operación cancelada");
        }
        MatLabSecurity.pausa();
    }

    private static void modificarUsuario() {
        MatLabSecurity.limpiarPantalla();
        System.out.print("ID del usuario a modificar: ");
        String id = MatLabSecurity.scanner.nextLine().trim();
        System.out.print("Nuevo nombre: ");
        String nombre = MatLabSecurity.scanner.nextLine().trim();

        Usuario usuario = new Usuario(0, nombre, "ACTIVO");
        if (usuario.esValido()) {
            System.out.println("[OK] Usuario con ID " + id + " modificado correctamente");
        } else {
            System.out.println("[ERROR] El nombre no puede estar vacío");
        }
        MatLabSecurity.pausa();
    }
}