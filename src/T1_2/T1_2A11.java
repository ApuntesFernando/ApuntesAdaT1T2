package T1_2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class T1_2A11 {
    public static void main(String[] args) {

        Path path = Paths.get("T1_2_Ejemplos/resumen.txt");

        if (!Files.exists(path)) {
            try{
                Files.createFile(path);
                System.out.println("Fichero creado satisfactoriamente");
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }

        try {
            String diario = Files.readString(Path.of("T1_2_Ejemplos/diario.txt"));
            String agenda = Files.readString(Path.of("T1_2_Ejemplos/agenda.txt"));
            Files.writeString(path, diario + agenda);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

    }
}
