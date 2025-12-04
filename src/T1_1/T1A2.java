package T1_1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class T1A2 {
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);

        System.out.println("Por favor, introduce el fichero a eliminar: ");
        String ruta = scan.nextLine();

        Path path = Paths.get(ruta);

        if (!Files.exists(path)) {

            System.out.println("El fichero introducido no existe");

        } else {

            System.out.println("Estas seguro que deseas eliminar el fichero?");
            String respuesta = scan.nextLine();

            if (respuesta.toLowerCase().contains("s")) {

                try {
                    Files.delete(path);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                if (Files.exists(path)) {
                    System.out.println("Algo ha salido mal");
                } else {
                    System.out.println("Archivo eliminado con éxito");
                }
            } else {
                System.out.println("Eliminación de archivo cancelada");
            }

        }






    }
}
