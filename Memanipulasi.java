import java.util.Scanner;

public class Memanipulasi {
    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6};
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah rotasi (k): ");
        int k = scanner.nextInt();
        scanner.close();

        k = k % data.length; 
        reverse(data, 0, data.length - 1);
        reverse(data, 0, k - 1);
        reverse(data, k, data.length - 1);
        
        for (int num : data) {
            System.out.print(num + " ");
        }
    }

    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
