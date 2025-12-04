package T1_2;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class T1_2A7 {
    public static void main(String[] args) {

        Path path = Paths.get("T1_2_Ejemplos/diario.txt");

        try(FileReader fr = new FileReader(path.toString())) {

            int frase;
            while((frase = fr.read()) != -1) {
                System.out.print((char)frase);
            }

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

    }
}
