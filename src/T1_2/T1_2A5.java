package T1_2;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class T1_2A5 {
    public static void main(String[] args) {

        Path path = Paths.get("imagenes/icono.png");

        if (!Files.exists(path)){
            System.out.println("No existe el archivo");
        } else {

            byte[] original = {-119, 80, 78, 71, 13, 10, 26, 10};
            byte[] archivoLeido = new byte[8];


            /*
            BufferedInputStream
             */
//            try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path.toString()))) {
//
//                int tamañoTotal = bis.read(archivoLeido);
//                if (tamañoTotal == 8 && Arrays.equals(original, archivoLeido)) {
//
//                    System.out.println("El fichero es un PNG");
//
//                } else {
//
//                    System.out.println("El fichero no es un PNG");
//
//                }
//
//            } catch (IOException e) {
//                System.err.println(e.getMessage());
//            }

            /*
            FileInputStream
             */

            try(FileInputStream fis = new FileInputStream(path.toString())) {

                int tamaño = fis.read(archivoLeido);
                if (tamaño == 8 && Arrays.equals(original,archivoLeido)) {

                    System.out.println("El fichero es un PNG");

                } else {

                    System.out.println("El fichero no es un PNG");

                }

            } catch (IOException e) {
                System.err.println(e.getMessage());

            }


        }


    }
}
