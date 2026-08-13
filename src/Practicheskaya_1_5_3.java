import java.lang.reflect.Array;
import java.util.Arrays;

public class Practicheskaya_1_5_3 {
    public static void main(String[] args) {
        printArray(new int[]{1, 2, 3, 4, 5, 6, 7, 8});
    }

    public static void printArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }

    public static int[] getSubArrayBetween(int[] numbers, int start, int end) {
        int count = 0;
        for (int number : numbers) {
            if (number >= start && number <= end) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;

        for (int number : numbers) {
            if (number >= start && number <= end) {
                result[index++] = number;
            }
        }

        return result;
    }

    public static int[] getMiddlePart(int[] numbers) {
        int length = numbers.length;
        int middle = length / 2;

        if (numbers.length % 2 == 0) {
            int[] result = new int[2];
            result[0] = numbers[middle - 1];
            result[1] = numbers[middle];

            return result;
        }
        return numbers;
    }

    public static int[] getMiddlePartWithCopy(int[] numbers) {
        int length = numbers.length;
        int middle = length / 2;

        return Arrays.copyOfRange(numbers, middle, middle + 1);

    }

    public static int[] mergeAndSort(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];

        int index = 0;
        for (int value : first) {
            result[index++] = value;
        }
        int bubble = result.length;
        for (int i = 0; i < bubble - 1; i++) {
            boolean swap = false;
            for (int j = 0; j < bubble - 1; j++) {
                int sw = result[j];
                result[j] = result[j + 1];
                result[j + 1] = sw;
                swap = true;

            }
            if (!swap) {
                break;
            }

        }
        return result;
    }

    public static int[] mergeAndSort2(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];

        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);

        Arrays.sort(result);

        return result;
    }

    public static void printOddNumbers(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i / 2 != 0) {
                System.out.println(i);
                System.out.println(", ");
            }

        }
    }
}