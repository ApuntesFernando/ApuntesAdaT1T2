package T1_1;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class T1A7 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Introduce una ruta de acceso: ");
        String ruta = scan.nextLine();
        Path path = Paths.get(ruta);

        if (!Files.exists(path) || !Files.isDirectory(path)) {

            System.out.println("La ruta introducida no es válida. ");

        } else {

            try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {

                stream.forEach(fichero -> {

                    String nombre = fichero.getFileName().toString();
                    if (nombre.endsWith(".java")) {

                        System.out.println("El archivo " + nombre + " es un archivo .java");

                    }

                });


            } catch (IOException e){
                System.err.println(e.getMessage());
            }

        }


    }

}
