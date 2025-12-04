package T1_2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class T1_2A3 {
    public static void main(String[] args) {

        Path origin = Paths.get("T1_2_Ejemplos/salida.bin");
        Path destiny = Paths.get("T1_2_Ejemplos/entrada.bin");

        if (!Files.exists(origin)) {
            try{
                Files.createFile(origin);
                System.out.println("Fichero creado. ");
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        } else if (!Files.exists(destiny)) {
            try{
                Files.createFile(destiny);
                System.out.println("Fichero creado. ");
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
        else {
            System.out.println("Ficheros existentes. ");
        }

        /*
        Java.io
         */
//        // Leer el fichero
//        List<Integer> datosLeidos = new ArrayList<>();
//
//        try(FileInputStream fis = new FileInputStream(origin.toString());
//        FileOutputStream fos = new FileOutputStream(destiny.toString())) {
//
//            int datoLeido;
//            while((datoLeido = fis.read()) != -1) {
//                datosLeidos.add(datoLeido);
//                System.out.println("Dato " + datoLeido + " añadido satisfactoriamente.");
//                fos.write(datoLeido);
//                System.out.println("Dato " + datoLeido + " escrito satisfactoriamente.");
//            }
//        } catch (IOException e) {
//            System.err.println(e.getMessage());
//        }

        /*
        Java.nio
         */
        try {
            byte[] bytesLeidos = Files.readAllBytes(origin);
            Files.write(destiny, bytesLeidos, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }



    }
}
