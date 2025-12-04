package T1_2;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class T1_2A2 {
    public static void main(String[] args) {

        Path path = Paths.get("T1_2_Ejemplos/salida.bin");
        if (!Files.exists(path)) {
            try {
                Files.createFile(path);
                System.out.println("Fichero creado.");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        try(FileInputStream fis = new FileInputStream(path.toString())) {
            int i;
            while((i = fis.read()) != -1) {
                System.out.println(i);
            }

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

    }
}
