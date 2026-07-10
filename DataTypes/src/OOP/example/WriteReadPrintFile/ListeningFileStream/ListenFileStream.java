package OOP.example.WriteReadPrintFile.ListeningFileStream;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ListenFileStream {
    public static void ListenFileStream() {
        try (FileInputStream fis = new FileInputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\ListeningFileStream\\video.mp3");
             FileOutputStream fos = new FileOutputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\ListeningFileStream\\start.mp3")) {

            BufferedInputStream bis = new BufferedInputStream(fis);
            BufferedOutputStream bos = new BufferedOutputStream(fos);

            long start = System.currentTimeMillis();

            int b;
            while ((b = bis.read()) != -1) {
                bos.write(b);
            }
            long end = System.currentTimeMillis();
            long duration = end - start;
            System.out.println("Copy completed in: " + duration + " ms");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void main() {
        ListenFileStream();
    }
}
