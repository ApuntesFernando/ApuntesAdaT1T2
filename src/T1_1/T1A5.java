package T1_1;

import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;

public class T1A5 {
    public static void main(String[] args) {

        final String markdown = "markdown";
        final String texto = "texto";


        Scanner scan = new Scanner(System.in);

        System.out.println("Introduce la carpeta desde donde deseas mover los ficheros: ");
        String origen = scan.nextLine();

        Path path = Paths.get(origen);

        if (!Files.exists(path)) {

            System.out.println("La ruta de origen no existe. Por favor, introduce una ruta válida. ");

        }

        try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {


            stream.forEach(fichero -> {

                String nombre = fichero.getFileName().toString();
                try {
                    if (nombre.endsWith(".md")) {

                        Files.move(fichero, Path.of(markdown).resolve(nombre));
                        System.out.println("El fichero " + fichero + " se ha movido a la carpeta markdown. ");
                    } else if (nombre.endsWith(".txt")) {

                        Files.move(fichero, Path.of(texto).resolve(nombre));
                        System.out.println("El fichero " + fichero + " se ha movido a la carpeta texto. ");

                    } else {

                        System.out.println("El archivo " + fichero + " no es ni un markdown ni un txt. ");

                    }

                } catch (IOException e) {

                    System.err.println(e.getMessage());
                }
            });

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }



    }
}
