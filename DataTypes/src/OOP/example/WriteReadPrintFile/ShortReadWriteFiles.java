package OOP.example.WriteReadPrintFile;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class ShortReadWriteFiles {
    public static void shortWayReader() {
        try {
            List<String> lines = Files.readAllLines(Paths.get("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\input.txt"));
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void shortWayWriter() {
        try {
            List<String> lineWrite = Arrays.asList(
                    "Hello , Java.nio.file !"
            );
            Files.write(Paths.get("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\print.txt"), lineWrite);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void main() {
//        shortWayReader();
        shortWayWriter();
    }
}
