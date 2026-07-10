package OOP.example.Generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UnboundedWilcard {
    //day la truong hop type data cu the
    public static <T> void printArrWithGeneric(List<T> array) {

        for (T element : array) {
            System.out.print(element + " ");
        }
    }

    //day la truong hop unbound Wildcard
    public static void printArrUnbounded(List<?> array) {
        for (Object element : array) {
            System.out.print(element + " ");
        }
    }

    public static void main(String[] args) {
        System.out.println();

        String names[] = {"laivu", "hoangvu"};
        ArrayList<String> array = new ArrayList<>(Arrays.asList(names));
        array.add("LaiHoangVu");

        Integer number[] = {1, 2, 3, 4, 5};

        printArrWithGeneric(Arrays.asList(array));
        printArrUnbounded(Arrays.asList(number));
    }

}
