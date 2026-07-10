package OOP.example.WriteReadPrintFile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class BufferedWriteRead {

    public static void BufferedReader() {
        try (FileReader fr = new FileReader("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\input.txt");) {
            BufferedReader bfr = new BufferedReader(fr);

            String line;
            while ((line = bfr.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void BufferedWriter() {
        try (FileWriter wr = new FileWriter("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\print.txt");
             BufferedWriter bwr = new BufferedWriter(wr);) {
            bwr.write("This is example for buffered Writer");
        } catch (
                Exception e) {
            System.out.println(e);
        }
    }

    static void main() {
//        BufferedReader();
        BufferedWriter();
    }
}
