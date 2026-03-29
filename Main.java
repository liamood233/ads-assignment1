import java.util.Scanner;

public class Main {
    //Task1
    public static int sumOfSquares(int n) {
        if (n == 1) return 1;
        return n * n + sumOfSquares(n - 1);
    }
    /*
    Time Complexity: O(n)
    Explanation: Function calls itself n times.
    Space Complexity: O(n) due to recursion stack.
    */


    //Task2
    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;

        return arr[n - 1] + sumArray(arr, n - 1);
    }
    /*
    Time Complexity: O(n)
    Explanation: Each element is processed once.
    Space Complexity: O(n)
    */


    //Task3
    public static int sumOfPowers(int b, int n) {
        if (n == 0) return 1;

        return power(b, n) + sumOfPowers(b, n - 1);
    }

    public static int power(int b, int n) {
        if (n == 0) return 1;
        return b * power(b, n - 1);
    }
    /*
    Time Complexity: O(n^2)
    Explanation: For each n, power() runs in O(n).
    Total = n + (n-1) + ... + 1 = O(n^2)
    Space Complexity: O(n)
    */


    //Task4
    public static void reversePrint(int n, Scanner sc) {
        if (n == 0) return;

        int x = sc.nextInt();
        reversePrint(n - 1, sc);
        System.out.print(x + " ");
    }
    /*
    Time Complexity: O(n)
    Explanation: Each element is read and printed once.
    Space Complexity: O(n)
    */


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // task1
        int n1 = 4;
        System.out.println("Sum of squares: " + sumOfSquares(n1));
        // task2
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println("Sum of array: " + sumArray(arr, arr.length));
        // task3
        int b = 4, n = 3;
        System.out.println("Sum of powers: " + sumOfPowers(b, n));
        // task4
        System.out.println("Enter n and then n numbers:");
        int n4 = sc.nextInt();
        reversePrint(n4, sc);
    }
}