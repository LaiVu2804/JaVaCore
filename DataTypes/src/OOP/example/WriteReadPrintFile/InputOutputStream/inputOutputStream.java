package OOP.example.WriteReadPrintFile.InputOutputStream;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class inputOutputStream {
    public static void printOutputIMG() {
        try (FileInputStream fis = new FileInputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\InputOutputStream\\demo.jpg");) {
            int sizeByte = fis.available(); //Trả về số byte có thể đọc
            double sizeMB = (double) sizeByte / (1024 * 1024);
            System.out.printf("Kich thuoc file: %.2f MB\n", sizeMB);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void printInputIMG() {
        try (FileInputStream fis = new FileInputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\InputOutputStream\\demo.jpg");
             FileOutputStream fos = new FileOutputStream("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\InputOutputStream\\copy.jpg")) {

            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void main() {
//        printOutputIMG();
        printInputIMG();
    }
}
