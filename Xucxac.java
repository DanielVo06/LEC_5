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
            System.out.println("Lần " + count + ": " + dice1 + " và " + dice2);
        } while (dice1 != dice2);

        System.out.println("Bạn đã đổ được đôi sau " + count + " lần!");
    }
}
