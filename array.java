import java.util.Scanner;

public class Arrays {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Read array
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // 1. Print array elements
        System.out.println("\nArray elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // 2. Replace negative numbers with zero
        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                arr[i] = 0;
            }
        }
        System.out.println("\nAfter replacing negatives with 0:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // 3. Print array in reverse order
        System.out.println("\nArray in reverse order:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        // 4. Find smallest element
        int min = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("\nSmallest element: " + min);

        // 5. Print elements at even index positions
        System.out.println("Elements at even index positions:");
        for (int i = 0; i < n; i += 2) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
