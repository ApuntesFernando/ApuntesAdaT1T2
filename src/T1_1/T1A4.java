package T1_1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class T1A4 {
    public static void main(String[] args) {

        List<String> rutas = List.of(
                "proyecto/src",
                "proyecto/docs",
                "proyecto/resources"
        );

        Path path = Paths.get("proyecto");

        if (!Files.exists(path)) {

            try {
                Files.createDirectory(path);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            System.out.println("Ruta " + path + " creada");

        }

        rutas.forEach(ruta -> {

            Path newPath = Paths.get(ruta);
            try {
                Files.createDirectories(newPath);
                System.out.println("Carpeta " + ruta + " creada con éxito");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });

    }
}
