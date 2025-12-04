package T1_2;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.*;
import java.util.Scanner;

public class T1_2A9 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        Path path = Paths.get("T1_2_Ejemplos/agenda.txt");

        if (!Files.exists(path)) {

            try {
                Files.createFile(path);
                System.out.println("Agenda creada satisfactoriamente");
            } catch (IOException e) {
                System.err.println(
                        e.getMessage()
                );
            }
        }

        System.out.println("Introduce un nombre: ");
        String nombre = scan.nextLine();
        System.out.println("Introduce el número de teléfono: ");
        String telefono = scan.nextLine();


        try(PrintWriter pw = new PrintWriter(new FileWriter(path.toString(), true), true)) {

            pw.print(nombre + " || " + telefono);
            pw.write(System.lineSeparator());

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }





    }
}
