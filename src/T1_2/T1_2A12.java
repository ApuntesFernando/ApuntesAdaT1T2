package T1_2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class T1_2A12 {
    public static void main(String[] args) {

        Path originA = Paths.get("T1_2_Ejemplos/a.txt");
        Path originB = Paths.get("T1_2_Ejemplos/b.txt");
        Path destiny = Paths.get("T1_2_Ejemplos/fusion.txt");

        if (!Files.exists(destiny)) {
            try{
                Files.createFile(destiny);
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }

        try(
                BufferedReader brA = Files.newBufferedReader(originA);
                BufferedReader brB = Files.newBufferedReader(originB);
                BufferedWriter bw = Files.newBufferedWriter(destiny)
                ) {

            String fraseA = brA.readLine();
            String fraseB = brB.readLine();

            while(fraseA  != null || fraseB != null ) {

                if (fraseA != null) {
                    bw.write(fraseA);
                    bw.newLine();
                    fraseA = brA.readLine();
                }
                if (fraseB != null) {
                    bw.write(fraseB);
                    bw.newLine();
                    fraseB = brB.readLine();
                }

            }

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }



    }
}
