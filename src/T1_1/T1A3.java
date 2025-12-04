package T1_1;

import java.io.IOException;
import java.nio.file.*;
import java.util.Scanner;

public class T1A3 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Path destino = Paths.get("respaldo");

        System.out.println("Introduce la ruta de origen para copiar los ficheros: ");
        String origen = scan.nextLine();
        Path path = Paths.get(origen);

        if (!Files.exists(path)) {
            System.out.println("La ruta introducida no existe. ");
        } else {

            try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {

                stream.forEach(fichero -> {

                    try {
                        /*
                        Files.copy necesita, como primero parámetro el fichero, y luego
                        la ruta de destino, añadiendo el resolve con el nombre del fichero
                         */
                        Files.copy(fichero, destino.resolve(fichero.getFileName()));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                });

            } catch (Exception e ){
                System.err.println(e.getMessage());
            }

        }



    }
}
