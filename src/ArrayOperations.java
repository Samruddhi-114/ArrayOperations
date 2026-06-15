 import java.util.Scanner;

public class ArrayOperations {

    public static void sortArray(int[] arr) {
        int n = arr.length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void findSecondHighestAndLowest(int[] arr) {
        int secondLowest = arr[1];
        int secondHighest = arr[arr.length - 2];

        System.out.println("Second Lowest Number: " + secondLowest);
        System.out.println("Second Highest Number: " + secondHighest);
    }
    // Bubble Sort Logic
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter 5 different numbers:");

        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        sortArray(numbers);

        System.out.print("Sorted Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println();

        findSecondHighestAndLowest(numbers);

        sc.close();
    }

}
