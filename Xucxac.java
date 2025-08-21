package Lec5;
import java.util.Random;

public class Xucxac {
    public static void main(String[] args) {
        Random rand = new Random();
        int dice1, dice2;
        int count = 0;

        do {
            dice1 = rand.nextInt(6) + 1;
            dice2 = rand.nextInt(6) + 1;
            count++;
            System.out.println("Lan " + count + ": " + dice1 + " va " + dice2);
        } while (dice1 != dice2);

        System.out.println("Ban đa đo đuoc đoi sau " + count + " lan!");
    }
}
