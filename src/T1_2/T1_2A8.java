package T1_2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class T1_2A8 {
    public static void main(String[] args) {

        Path path = Paths.get("T1_2_Ejemplos/diario.txt");

        if (!Files.exists(path)) {

            System.out.println("El fichero no existe");

        }

        int conteoLinea = 0;

        try(BufferedReader br = new BufferedReader(new FileReader(path.toString()))) {

            String frase ;
            while ((frase = br.readLine()) != null) {
                conteoLinea++;
                System.out.println("[Linea " + conteoLinea + "]: " + frase);

            }

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

    }
}
