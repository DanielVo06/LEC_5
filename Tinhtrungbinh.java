package Lec5;
import java.util.Scanner;

public class Tinhtrungbinh {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0, sum = 0, number;

        System.out.println("Nhập số (nhập 0 để dừng):");
        while (true) {
            number = scanner.nextInt();
            if (number == 0) break;
            sum += number;
            count++;
        }

        if (count > 0) {
            double avg = (double) sum / count;
            System.out.println("Giá trị trung bình là: " + avg);
        } else {
            System.out.println("Không có số nào để tính trung bình.");
        }
        scanner.close();
    }
}
