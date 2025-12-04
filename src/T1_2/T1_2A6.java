package T1_2;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class T1_2A6 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Path path = Paths.get("T1_2_Ejemplos/diario.txt");

        if (!Files.exists(path)) {
            try {
                Files.createFile(path);
                System.out.println("Diario creado satisfactoriamente...");
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }

        System.out.println("""
                ===Bienvenido a tu diario===
                Introduce una frase para hoy: """);
        String frase = scan.nextLine();

        try(FileWriter fw = new FileWriter(path.toString(), true)) {

            fw.write(frase);
            System.out.println("Frase añadida satisfactoriamente");
            fw.write(System.lineSeparator());

        } catch (IOException e) {
            System.err.println(e.getMessage());

        }


    }
}
