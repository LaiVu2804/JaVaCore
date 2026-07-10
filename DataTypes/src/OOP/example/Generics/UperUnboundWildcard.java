package OOP.example.Generics;

import java.util.Arrays;
import java.util.List;

public class UperUnboundWildcard {

    //Bat buoc ? la lop ke thua theo type data da dinh san
    public static void printNumber(List<? extends Number> list) {
        for (Object n : list) {
            System.out.print(n);
        }
    }

    public static void main(String[] args) {
        printNumber(Arrays.asList(1, 2, 3, 4, 5));
    }
}
