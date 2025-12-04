package Chaty;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class EjercicioFicheros {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int opcion ;

        do {

            opcion = menu();
            switch (opcion) {

                case 1 -> {
                    System.out.println("Has seleccionado: Listar contenido de /entrada (Tanto ficheros como directorios)");
                    opcion1();
                }
                case 2 -> {
                    System.out.println("Has seleccionado: Ordenar ficheros por tipo (.txt -> textos/, .jpg -> imagenes/)");
                    opcion2();
                }
                case 3 -> {
                    System.out.println("Has seleccionado: Crear estructura del proyecto");
                    opcion3();
                }
                case 4 -> {
                    System.out.println("Has seleccionado: Copia de seguridad (sin sobrescribir)");
                    opcion4();
                }
                case 5 -> {
                    System.out.println("Has seleccionado: Eliminar un fichero del proyecto");
                    opcion5();
                }
                case 6 -> {
                    System.out.println("Has seleccionado: Calcular tamaño total de /entrada");
                    opcion6();
                }
                case 7 -> {
                    System.out.println("Has seleccionado: Buscar todos los .txt en /entrada");
                    opcion7();
                }

            }

        } while (opcion != 0);








    }



    public static int menu() {

        Scanner scan = new Scanner(System.in);

        int opc = 0;

        do {
            System.out.println("""
                    === GESTOR MULTIMEDIA === 
                    1. Listar contenido de /entrada (Tanto ficheros como directorios)
                    2. Ordenar ficheros por tipo (.txt -> textos/, .jpg -> imagenes/)
                    3. Crear estructura del proyecto
                    4. Copia de seguridad (sin sobrescribir)
                    5. Eliminar un fichero del proyecto
                    6. Calcular tamaño total de /entrada
                    7. Buscar todos los .txt en /entrada
                    0. Salir
                    """);
            opc = scan.nextInt();
        } while(opc > 7 || opc < 0);

        return opc;

    }

    public static void opcion1(){

        Path path = Paths.get("multimedia/entrada");

        try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {

            stream.forEach(fichero -> {

                if (Files.isRegularFile(fichero)) {

                    System.out.println("[FILE] " + fichero.getFileName().toString());

                } else if (Files.isDirectory(fichero)) {
                    System.out.println("[DIR] " + fichero.getFileName().toString());
                }

            });



        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

    }

    public static void opcion2(){

        List<String> rutas = List.of(
                "multimedia/textos",
                "multimedia/imagenes"
        );
        Path originPath = Paths.get("multimedia/entrada");

        rutas.forEach(ruta -> {
            Path path = Paths.get(ruta);
            if (!Files.exists(path)) {
                try {
                    System.out.println("Creando la ruta.... " + ruta);
                    Files.createDirectories(path);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        try(DirectoryStream<Path> stream = Files.newDirectoryStream(originPath)) {

            stream.forEach( fichero -> {
                String nombre = fichero.getFileName().toString();
                try {
                    if (nombre.endsWith(".txt")) {
                        Files.move(fichero, Path.of("multimedia/textos").resolve(nombre));
                        System.out.println("Fichero " + nombre + " movido a la carpeta textos");
                    } else if (nombre.endsWith(".jpg")) {
                        Files.move(fichero, Path.of("multimedia/imagenes").resolve(nombre));
                        System.out.println("Fichero " + nombre + " movido a la carpeta imagenes");
                    }
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            });

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

    }

    public static void opcion3(){

        List<String> rutas = List.of(
                "proyecto/src",
                "proyecto/docs",
                "proyecto/resources"
        );

        rutas.forEach(ruta -> {

            Path path = Paths.get(ruta);
            try {
                if (!Files.exists(path)) {
                    Files.createDirectories(path);
                    System.out.println("Ruta " + ruta + " creada.");
                } else {
                    System.out.println("La ruta " + path.getFileName().toString() + " ya existe.");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });


    }

    public static void opcion4(){

        Path originPath = Paths.get("multimedia/entrada");
        Path destinyPath = Paths.get("multimedia/backup");


        try(DirectoryStream<Path> stream = Files.newDirectoryStream(originPath)) {

            stream.forEach(fichero -> {

                String nombre = fichero.getFileName().toString();
                try {
                    if (Files.exists(destinyPath.resolve(nombre))) {
                        System.out.println("Ignorado: El fichero ya existia en el directorio. ");
                    } else {
                        Files.copy(fichero, destinyPath.resolve(nombre));
                        System.out.println("Fichero " + nombre + " copiado a la carpeta de backup");
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            });

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }





    }

    public static void opcion5(){

        Scanner scan = new Scanner(System.in);

        System.out.println("Introduce el nombre del fichero a eliminar. ");
        String ruta = scan.nextLine();

        Path path = Paths.get(ruta);

        if (!Files.exists(path)) {
            System.out.println("La ruta introducida no existe. ");
        } else {

            System.out.println("Estas seguro que deseas eliminar el fichero " + path.getFileName().toString() + "?");
            String answer = scan.nextLine();
            if (answer.toLowerCase().contains("n")) {

                System.out.println("Cancelando operación...");

            } else if (answer.toLowerCase().contains("s")) {
                try {
                    Files.delete(path);
                    System.out.println("Fichero " + path.getFileName().toString() + " eliminado.");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        }

    }

    public static void opcion6(){

        long[] totalSize = new long[1];

        Path path = Paths.get("multimedia/entrada");

        try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
            stream.forEach(fichero -> {
                try {
                    if (Files.isRegularFile(fichero)) {
                        long size = Files.size(fichero);
                        totalSize[0]+= size;
                        System.out.println("El fichero " + fichero.getFileName().toString() + " tiene un tamaño de " + size + " bytes.");
                    }
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            });
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("El tamaño total de la carpeta es de " + totalSize[0] + " bytes.");
    }

    public static void opcion7(){

        Path path = Paths.get("multimedia/entrada");
        Map<String, Long> mapa = new HashMap<>();

        try(DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {

            stream.forEach(fichero -> {


                if (fichero.getFileName().toString().endsWith(".txt")) {
                try {
                    long size = Files.size(fichero);
                    String nombre = fichero.getFileName().toString();
                    mapa.put(nombre, size);

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }});

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        mapa.forEach((clave,valor) -> {

            System.out.println("El fichero de texto " + clave+ " tiene un tamaño de " + valor + " bytes");

        });

    }



}
