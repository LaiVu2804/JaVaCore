package OOP.example.WriteReadPrintFile.BufferInputOutputStream;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class bufferInputOutput {
    public static void BufferOutputInputStream() {
        try (FileInputStream fis = new FileInputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\BufferInputOutputStream\\demo.jpg");
             FileOutputStream fos = new FileOutputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\BufferInputOutputStream\\copy.jpg")) {

            BufferedInputStream bis = new BufferedInputStream(fis);
            BufferedOutputStream bos = new BufferedOutputStream(fos);

            int b;
            while ((b = bis.read()) != -1) {
                bos.write(b);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void main() {
        BufferOutputInputStream();
    }
}
