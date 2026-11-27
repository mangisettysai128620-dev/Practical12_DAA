import java.util.Scanner;

public class TravellingSalesman {
    static final int INF = 99999;
    static int minimum = Integer.MAX_VALUE;
    static int[] bestPath;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        int n = scanner.nextInt();

        int[][] cost = new int[n][n];
        System.out.println("Enter cost matrix (99999 for no route):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = scanner.nextInt();
            }
        }

        if (n == 1) {
            System.out.println("Minimum cost: 0");
            System.out.println("Best path: 0 0");
            scanner.close();
            return;
        }

        // Cities 1 through n - 1 will be permuted; city 0 is fixed at start and end
        int[] cities = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            cities[i] = i + 1;
        }

        permute(cities, 0, cost, n);

        if (minimum >= INF) {
            System.out.println("Tour is not possible");
        } else {
            System.out.println("Minimum cost: " + minimum);
            System.out.print("Best path:");
            for (int city : bestPath) {
                System.out.print(" " + city);
            }
            System.out.println();
        }

        scanner.close();
    }

    static void permute(int[] arr, int index, int[][] cost, int n) {
        if (index == arr.length) {
            evaluateTour(arr, cost, n);
            return;
        }

        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);
            permute(arr, index + 1, cost, n);
            swap(arr, index, i); // backtrack
        }
    }

    static void evaluateTour(int[] perm, int[][] cost, int n) {
        int[] currentPath = new int[n + 1];
        currentPath[0] = 0;
        for (int i = 0; i < perm.length; i++) {
            currentPath[i + 1] = perm[i];
        }
        currentPath[n] = 0;

        int total = 0;
        for (int i = 0; i < n; i++) {
            total += cost[currentPath[i]][currentPath[i + 1]];
        }

        if (total < minimum) {
            minimum = total;
            bestPath = currentPath;
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
