import basic.*;

public class Main {
    public static void main(String[] args) {
        EvenOdd evenOdd = new EvenOdd();

        int[] array = {4,56,1,23,44,6};

        int[] result = evenOdd.getEvenOddCount(array);

        System.out.println("Even: " + result[0]);
        System.out.println("Odd: " + result[1]);
    }
}

