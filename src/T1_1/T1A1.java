package T1_1;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class T1A1 {

    public static void main(String[] args) {


        List<String> carpetas = List.of(
                "src/T1_1",
                "src/T1_2",
                "src/T1_2_1",
                "src/T1_3",
                "src/T1_4_1",
                "src/T1_4_2",
                "src/T1_4_3"
        );

        carpetas.forEach(ruta -> {

            Path path = Paths.get(ruta);
            if (!Files.exists(path)) {

                System.out.println("La ruta " + ruta + " no existe. Creando la ruta... ");
                try {
                    Files.createDirectories(path);
                    System.out.println("Ruta + " + ruta + " creada. ");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }

            Path destino = Paths.get("src/T1_1");
            if (!Files.exists(destino)){
                System.out.println("La ruta no existe. ");
            }

            try(DirectoryStream<Path> stream = Files.newDirectoryStream(Path.of("src"))) {

                stream.forEach(fichero -> {

                    if (Files.isRegularFile(fichero)) {

                        String nombre = fichero.getFileName().toString();

                        try {
                            Files.move(fichero, destino.resolve(nombre));
                            System.out.println("Se ha movido el fichero " + nombre + " a la carpeta " + destino.toString());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }

                    }

                });

            } catch (IOException e) {

                System.err.println(e.getMessage());

            }



        });







    }

}
