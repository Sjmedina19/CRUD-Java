
import java.io.*;
import java.util.*;




public class CRUDArchivo {
    private static final String ARCHIVO = "usuarios.txt";

public static void crearUsuario(usuario usuario) 
throws IOException {
    FileWriter fw = new FileWriter(ARCHIVO, true);
    BufferedWriter bw = new BufferedWriter(fw);
    bw.write(usuario.toString());
    bw.newLine();
    bw.close();
    System.out.println("Usuario creado: " + usuario);
}
public static List<usuario> leerUsuarios() 
throws IOException {
    List<usuario> lista = new ArrayList<>();
    Scanner sc = new Scanner(new File(ARCHIVO));

    while (sc.hasNextLine()) {
        String[] datos = sc.nextLine().split(",");
        lista.add(new usuario(
            Integer.parseInt(datos[0]),
            datos[1],
            datos[2]));
    }
    sc.close();
    return lista;
}
    
public static void actualizarUsuario(int id, 
String nuevoNombre, String nuevoEmail) 
throws IOException {

    List<usuario> lista = leerUsuarios();
    BufferedWriter bw = 
        new BufferedWriter(new FileWriter("usuarios.txt"));

    for (usuario u : lista) {
        if (u.getId() == id) {
            u.setNombre(nuevoNombre);
            u.setEmail(nuevoEmail);
        }
        bw.write(u.toString());
        bw.newLine();
    }
    bw.close();
}
public static void eliminarUsuario(int id) 
throws IOException {

    List<usuario> lista = leerUsuarios();
    BufferedWriter bw = 
        new BufferedWriter(new FileWriter(ARCHIVO));

    for (usuario u : lista) {
        if (u.getId() != id) {
            bw.write(u.toString());
            bw.newLine();
        }
    }
    bw.close();
}
 }