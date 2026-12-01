
import java.util.*;

public class ArrayPrograms {

    public static void main(String[] args) {

        int[] arr = {10, 20, -5, 0, 30, -10, 20, 0, 5};
        int[] arr2 = {20, 30, 40, 50};

        // 1. Sum of elements at even indexes
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                sum += arr[i];
            }
        }
        System.out.println("1. Sum of even indexes: " + sum);


        // 2. Average of positive numbers
        int total = 0, count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                total += arr[i];
                count++;
            }
        }
        if (count > 0) {
            System.out.println("2. Average of positive numbers: " + (double) total / count);
        } else {
            System.out.println("2. No positive numbers");
        }


        // 3. Count zero elements
        int zeros = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                zeros++;
            }
        }
        System.out.println("3. Zero elements: " + zeros);


        // 4. Copy one array into another
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        System.out.println("4. Copied array: " + Arrays.toString(copy));


        // 5. Merge two arrays
        int[] merge = new int[arr.length + arr2.length];
        for (int i = 0; i < arr.length; i++) {
            merge[i] = arr[i];
        }
        for (int i = 0; i < arr2.length; i++) {
            merge[arr.length + i] = arr2[i];
        }
        System.out.println("5. Merged array: " + Arrays.toString(merge));


        // 6. Frequency of a given element
        int key = 20, frequency = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                frequency++;
            }
        }
        System.out.println("6. Frequency of " + key + ": " + frequency);


        // 7. Find duplicate elements
        System.out.print("7. Duplicate elements: ");
        for (int i = 0; i < arr.length; i++) {
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        break;
                    }
                }
            }
        }
        System.out.println();


        // 8. Rotate array one position to the left
        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;
        System.out.println("8. Left rotated array: " + Arrays.toString(arr));


        // 9. Common elements between two arrays
        System.out.print("9. Common elements: ");
        for (int i = 0; i < arr.length; i++) {
            boolean alreadyPrinted = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                for (int j = 0; j < arr2.length; j++) {
                    if (arr[i] == arr2[j]) {
                        System.out.print(arr[i] + " ");
                        break;
                    }
                }
            }
        }
        System.out.println();


        // 10. Separate positive and negative elements
        int positiveCount = 0, negativeCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positiveCount++;
            } else if (arr[i] < 0) {
                negativeCount++;
            }
        }

        int[] positive = new int[positiveCount];
        int[] negative = new int[negativeCount];

        int p = 0, n = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positive[p++] = arr[i];
            } else if (arr[i] < 0) {
                negative[n++] = arr[i];
            }
        }

        System.out.println("10. Positive elements: " + Arrays.toString(positive));
        System.out.println("10. Negative elements: " + Arrays.toString(negative));
    }
}
