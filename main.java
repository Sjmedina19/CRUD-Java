import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Menú CRUD Usuarios");
            System.out.println("1. Crear usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            String linea = sc.nextLine();
            int opcion = 0;
            try {
                opcion = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Intente de nuevo.\n");
                continue;
            }

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        CRUDArchivo.crearUsuario(new usuario(id, nombre, email));
                        System.out.println("Usuario creado.\n");
                        break;
                    case 2:
                        List<usuario> lista = CRUDArchivo.leerUsuarios();
                        if (lista.isEmpty()) {
                            System.out.println("No hay usuarios registrados.\n");
                        } else {
                            System.out.println("Usuarios:");
                            for (usuario u : lista) {
                                System.out.println(u);
                            }
                            System.out.println();
                        }
                        break;
                    case 3:
                        System.out.print("ID a actualizar: ");
                        int idA = Integer.parseInt(sc.nextLine());
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = sc.nextLine();
                        System.out.print("Nuevo email: ");
                        String nuevoEmail = sc.nextLine();
                        CRUDArchivo.actualizarUsuario(idA, nuevoNombre, nuevoEmail);
                        System.out.println("Usuario actualizado.\n");
                        break;
                    case 4:
                        System.out.print("ID a eliminar: ");
                        int idE = Integer.parseInt(sc.nextLine());
                        CRUDArchivo.eliminarUsuario(idE);
                        System.out.println("Usuario eliminado.\n");
                        break;
                    case 5:
                        System.out.println("Saliendo...");
                        sc.close();
                        return;
                    default:
                        System.out.println("Opción no reconocida.\n");
                }
            } catch (IOException e) {
                System.out.println("Error de E/S: " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "\n");
            }
        }
    }
}


   

