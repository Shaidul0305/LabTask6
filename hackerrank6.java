import java.util.Scanner;

public class hackerrank6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt(); // number of queries

        for (int j = 0; j < q; j++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();

            int sum = a;

            for (int i = 0; i < n; i++) {
                sum += b * (1 << i); // 1 << i is 2^i
                System.out.print(sum + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
