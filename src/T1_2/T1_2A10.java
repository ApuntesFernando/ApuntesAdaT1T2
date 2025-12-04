package T1_2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class T1_2A10 {
    public static void main(String[] args) {


        Path path = Paths.get("T1_2_Ejemplos/agenda.txt");

        if (!Files.exists(path)) {
            System.out.println("El fichero no existe");
        }

        try {
            String agenda = Files.readString(Path.of("src/T1_1/Teoria.md"));
            System.out.println(agenda);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
