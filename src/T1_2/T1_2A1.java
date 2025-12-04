package T1_2;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class T1_2A1 {
    public static void main(String[] args) {

        Path path = Paths.get("T1_2_Ejemplos/salida.bin");

        byte[] escritura = {68,69,70};

        if (!Files.exists(path)) {

            try {
                Files.createFile(path);
                System.out.println("Fichero creado.");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } else {
            System.out.println("El fichero ya existe.");
        }

        try(FileOutputStream fos = new FileOutputStream("T1_2_Ejemplos/salida.bin", true)) {

            fos.write(escritura);
            System.out.println("Datos escritos correctamente.");

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

        try {
            Files.write(path, escritura, StandardOpenOption.APPEND);
            System.out.println("Datos escritos correctamente");
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }
}
