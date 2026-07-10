package OOP.example.WriteReadPrintFile.BaiTapWriteRead;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BufferedReaderWriter {

    public static void writer(List<Student> students, double averageScore) {
        try (FileWriter wr = new FileWriter("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\BaiTapWriteRead\\printStudents.txt");
             BufferedWriter bwr = new BufferedWriter(wr);

             PrintWriter pwr = new PrintWriter(bwr);) {
            pwr.printf("================ STUDENT REPORT ==============\n");
            pwr.printf("%-12s %-7s %-8s\n", "Name", "Score", "Pass/Fail");
            pwr.printf("--------------------------------------------------\n");

            for (Student s : students) {
                String Status = s.getScore() >= 5.0 ? "PASS" : "FAIL";
                pwr.printf("%-12s %-7s %-8s\n", s.getName(), s.getScore(), Status);
            }

            pwr.printf("-----------------------------------\n");

            pwr.printf("Average score: %.2f\n", averageScore);
            pwr.println("================================================");

        } catch (
                Exception e) {
            System.out.println(e);
        }
    }

    public static List<Student> reader() {
        List<Student> list = new ArrayList<>();
        try (FileReader fr = new FileReader("D:\\JaVa\\JavaCore\\DataTypes\\src\\OOP\\example\\WriteReadPrintFile\\BaiTapWriteRead\\Students.txt");) {
            BufferedReader bfr = new BufferedReader(fr);

            String line;
            while ((line = bfr.readLine()) != null) {

                String[] temp = line.split(",");
                double score = Double.valueOf(temp[1]); //doi score sang kieu doi tuong
                list.add(new Student(temp[0], score)); // tao list moi , luu name
                //new Student(temp[0] => la lay ra name
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        return list;
    }

    static void main() {
        List<Student> listSDT = reader();
        for (Student student : listSDT) {
            System.out.println(student);
        }

        double totalScore = 0;
        for (Student student : listSDT) {
            totalScore += student.getScore();
        }
        System.out.println("Total score: " + totalScore);

        double averageScore = totalScore / listSDT.size();
        System.out.println("Average score = " + averageScore);

        writer(listSDT,averageScore);
    }
}
