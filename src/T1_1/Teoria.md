# Ficheros

```Fichero``` 
Conjunto lógico de información o de datos que se desigtna con uin nombre y se configura como una unidad autónoma completa.  
**Otra definición**  
Unidad de información almacenada en un sistema informático, identificada por un nombre y una extensión, que contiene datos organizados 
y a los que un programa puede acceder, leer, modificar o eliminar.  

## Opciones de Java para trabajar con archivos

### ```Java.io``` 
* Primera API de entrada/salida. Ofrece clases como: 
  * ```File```
  * ```InputStream```
  * ```OutputStream```
  * ```Reader```
  * ```Writer```
    * Permite realizar operaciones básicas pero de forma limitada y poco robusta.
### ```Java.nio```
* Ampliado con el paquete ```Java.nio.file```. Ofrece clases modernas como:
  * ```Path```
  * ```Files```
  * ```DirectoryStream```

## ¿Cúal usar y por qué?  
Aunque ```java.io.file``` aún funciona, está limitado. Es recomendable usar ```java.nio.file``` siempre que sea posible.  
* Mejor gestión de errores.
* Soporte para rutas absolutas, relativas y enlaces simbólicos.
* Métodos directos para copiar, borrar y leer archivos.
* Más control y modularidad.

## Paquetes que incluye java.io
### Entrada/salida en archivos
* ```File``` Representa rutas de archivos/directorios.
* ```FileInputStream, FileOutputStream``` Lectura/escritura en binario.
* ```FileReader, FileWriter``` lectura/escritura en texto.

### Lectura/escritura con buffers  
* ```BufferedReader, BufferedWriter``` lectura/escritura en texto mediante buffer.
* ```BufferedInputStream, BufferedOutputStream``` lectura, escritura de binarios mediante buffer.

### Serialización
* ```ObjectInputStream, ObjectOutputStream```
* ```Serializable(interfaz)```

### Comunicación entre procesos
* ```PipedInputSteram, PipedOutputStream```
* ```PipedReader, PipedWriter``

### Flujos abstractos
* ```InputStream, OutputStream``` (Son clases abstractas)
  * De estas clases heredan las clases FileInputStream, FileOutputStream, BufferedInputStream, BufferedOutputStream
    * **Ofrece métodos como:**
      * ```void write(int b)``` -> Escritura
      * ```void write(byte[] buffer)``` -> Escritura
      * ```int read()``` -> Lectura
      * ```int read(byte[] buffer)``` -> Lectura
      * ```close()```
* ```Reader, Writer``` (Son clases abstractas)
  * De esta clase heredan las clases FileReader, FileWriter, BufferedReader, BufferedWriter, PrintWriter, InputStreamReader (que convierte bytes en caracteres), StringReader, StringWriter
    * **Ofrece métodos como:**
      * ```int read()``` -> Lectura
      * ```int read(char[] buffer)``` -> Lectura
      * ```void write(int c)``` -> Escritura
      * ```void write(char[] buffer)``` -> Escritura

### Otros
* ```PrintWriter, PrintStream```
* ```IOException, EOFException, FileNotFoundException``` 

## Crear un objeto File
```java
File f = new File("C\\Users\\temp\\data.txt");
```
Un objeto ``File`` **NO es el fichero real**. No tiene los datos que contiene el fichero. Es un objeto que contiene métodos que  
afectan al directorio o archivo y funciones para la manipulación real del archivo.   

## ¿Qué ofrece java.nio.file? 

### Clases principales
* ``Path`` Representa la ruta de un archivo o un directorio independiente del sistema operativo.
  ```java
    Path ruta = Path.of("archivos/ejemplo.txt");
  ```
* ```Paths``` Clase auxiliar que se usa para construir objetos a partir de una cadena de texto
  ```java
  Path ruta = Paths.get("archivos/ejemplo.txt");
  ```
* ```Files``` Clase con métodos estáticos para operar directamente sobre archivos y carpetas:
  * crear, borrar, copiar, mover, leer y escribir.
* ```DirectoryStream``` Permite recorrer el contenido de un directorio como si fuera una colección. Seguro y compatible con ```try-with-resources```

## Operaciones básicas con ficheros
Un objeto ```Path``` representa la ruta relativa al fichero que queremos acceder. Si no existe, no falla ya que ```Paths.get()``` solo crea una representación  
en memoria de la ruta.

```java
Path path = Paths.get("documentos/nota.txt");
```

* ### Comprobar si existe un fichero ```Files.exists()```

```java
boolean exists = Files.exists(archivio);
```

* ### Crear un archivo. (Devuelve la ruta del archivo creado)

```java
Path newFile = Files.createFile(archivo); //La variable "archivo" debe ser una variable de tipo Path.
```

* ### Borrar un fichero

```java
Files.delete(path);
```

* ### Copiar un fichero: (Devuelve la ruta del fichero copiado)
  * Para este método, debemos rellenar los argumentos en este orden:
    * Fichero que se va a copiar
    * Ruta de destino. Por norma general, hay que decirle que coja el nombre del fichero para que cuando lo copie, no copie toda la ruta y modifique el fichero 
      para ello lo haremos con resolve(fichero.getFileName())
    ```java
    Path copiedFile = Files.copy(archivo, ruta.resolve(archivo.getFileName()), StandardCopyOption.REPLACE_EXISTING);
    ```

* ### Mover (o renombrar) un fichero.(Devuelve la ruta del fichero movido)
  * Para este método, debemos rellenar los argumentos en este orden:
    * Fichero que se va a mover
    * Ruta de destino. Por norma general, hay que decirle que coja el nombre del fichero para que cuando lo copie, no copie toda la ruta y modifique el fichero
      para ello lo haremos con resolve(fichero.getFileName())
    ```java
    Path movedFile = Files.move(archivo, ruta.resolve(archivo.getFileName()), StandardCopyOption.REPLACE_EXISTING);
    ```

* ### Devolver el tamaño en bytes del fichero
  * ``¡¡¡ OJO !!!`` por que el path debe apuntar al fichero. Si apunta a un directorio, dara excepción(```IOException o AccessDeniedException```)  
    ya que no se puede obtener el tamaño de un directorio directamente. Habría que sumar el tamaño de todos los ficheros dentro de el.
    * Para guardar el tamaño usaremos un ```long```.
    ```java
    Path path = Path.of("fichero.txt");
    long size = Files.size(path); // Ahora size tiene el tamaño de path. 
    ```

## Operaciones básicas con directorios

* ### Crear una ruta (Path)
  * ```Paths.get()``` Es un método estático que crea un objeto de tipo Path. Puede apuntar tanto a directorios como a ficheros.
  
  ```java
  Path carpeta = Paths.get("src"); // <- Apunta a una carpeta
  Path file = Paths.get("src/T1_1/T1A1"); // <- Apunta a un fichero
  ```
  
* ### Crear un directorio (Devuelve la ruta del directorio creado)
```java
Path newDir = Files.createDirectory("src/newDirectory");
```
* ### Crear varios directorios anidados (Devuelve la ruta del último directorio creado)
  * Si queremos crear solo una ruta de directorios anidados lo haremos de la siguiente manera.
  ```java
  Path directorioAnidado = Files.createDirectories("src/directorioUno/directorioDos/directorioTres");
  ```
  * Pero, si queremos crear una lista de directorios dentro de una misma carpeta, lo podemos hacer de la siguiente manera.
  ```java
  
          List<String> carpetas = List.of(
                "src/T1_1",
                "src/T1_2",
                "src/T1_2_1",
                "src/T1_3",
                "src/T1_4_1",
                "src/T1_4_2",
                "src/T1_4_3"
        );

        carpetas.forEach(ruta -> {

            Path path = Paths.get(ruta);
            if (!Files.exists(path)) {

                System.out.println("La ruta " + ruta + " no existe. Creando la ruta... ");
                try {
                    Files.createDirectories(path);
                    System.out.println("Ruta + " + ruta + " creada. ");
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
  
  ```
  
* ### Comprobar que un directorio existe

```java
boolean exists = Files.exists(path);
```

* ### Listar el contenido de un directorio
  * Para poder hacer esto, tendremos que utilizar ```DirectoryStream<Path> (de tipo Path)``` para que podamos recorrer cada fichero que hay dentro del directorio.
  ```java
  
  try (DirectoryStream<Path> stream = Files.newDirectoryStream(Path.of("src/T1_1"))) {
    for (Path archivo : stream) {
        System.out.println(archivo.getFileName());
    }
  } catch (IOException e) {
  e.printStackTrace();
  }
  
  ```






