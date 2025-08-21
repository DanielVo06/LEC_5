package Lec5;
import java.util.Scanner;

public class Kiemtrasonguyento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số nguyên N (>1): ");
        int n = scanner.nextInt();

        if (n <= 1) {
            System.out.println("N phải lớn hơn 1!");
        } else {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(n + " là số nguyên tố.");
            } else {
                System.out.println(n + " không phải số nguyên tố.");
            }
        }
        scanner.close();
    }
}
