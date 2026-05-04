package basic;

public class EvenOdd {
    public int[] getEvenOddCount (int[] numbers) {
        int[] result = new int[2];
        for (int num: numbers) {
            boolean isEven = num % 2 == 0;
            result[isEven ? 0 : 1]++;
        }
        return result;
    }
}
