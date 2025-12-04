package T1_1;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class T1A6 {

    public static void main(String[] args) {


        long[] suma = new long[2];
        suma[1] = 0;
        String[] ficheroPesado = new String[1];

        Scanner scan = new Scanner(System.in);

        System.out.println("Introduce una ruta para calcular su tamaño: ");
        String ruta = scan.nextLine();

        Path path = Paths.get(ruta);

        if(!Files.exists(path) || !Files.isDirectory(path)) {

            System.out.println("Ruta invalida. ");

        } else {

            try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)){

                stream.forEach(fichero -> {

                    if (Files.isRegularFile(fichero)) {

                        try {
                            suma[0] += Files.size(fichero);
                            System.out.println("El fichero " + fichero.getFileName().toString() + " tiene un peso de " + Files.size(fichero) + " bytes.");
                            if (Files.size(fichero) > suma[1]) {
                                suma[1] = Files.size(fichero);
                                ficheroPesado[0] = fichero.getFileName().toString();
                            }
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }


                    }

                });


            } catch (IOException e) {

                System.err.println(e.getMessage());

            }
            System.out.println("El tamaño total de la carpeta es de " + suma[0] + " bytes. ");
            System.out.println("El archivo mas pesado es: " + ficheroPesado[0]);

        }




    }

}
