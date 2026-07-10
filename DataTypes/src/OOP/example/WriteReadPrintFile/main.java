package OOP.example.WriteReadPrintFile;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class main {

    public static void printReaderEX() {
        try (FileReader file = new FileReader("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\input.txt")) {
            int c;
            while ((c = file.read()) != -1) { //Đọc từng ký tự , trả về int
                System.out.print((char) c);     // Ép int về char để hiển thị
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void printWriter(){
        try(PrintWriter pw = new PrintWriter("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\output.txt")){
        pw.println("Hello World\n");
        pw.printf("Number: %d, String: %s\n", 10, "Java Core");
        }
        catch (Exception e){
            System.out.println(e);
        }
    }

    static void main() {
//        printReaderEX();
//        fileWriterEX();
        printWriter();
    }
}
