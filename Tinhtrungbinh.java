package Lec5;
import java.util.Scanner;

public class Tinhtrungbinh {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0, sum = 0, number;

        System.out.println("Nhap so (nhap 0 đe dung):");
        while (true) {
            number = scanner.nextInt();
            if (number == 0) break;
            sum += number;
            count++;
        }

        if (count > 0) {
            double avg = (double) sum / count;
            System.out.println("Gia tri trung binh là: " + avg);
        } else {
            System.out.println("Khong co so nao đe tinh trung binh.");
        }
        scanner.close();
    }
}
