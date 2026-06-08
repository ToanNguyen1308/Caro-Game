package caro.bo;

import java.util.Random;

import caro.values.Value;

public class TestAI {
    private static final Random rand = new Random();
    private static int x;
    private static int y;

    public static void main(String[] args) {
        CaroAI caroAI = new CaroAI(1);

        for (int i = 0; i < 5; i++) {
            random();
            while (!caroAI.isClickable(x, y)) {
                random();
            }

            System.out.println("Nuoc di cua nguoi choi: " + x + " " + y);
            caroAI.update(x, y, Value.USER_VALUE);
            if (caroAI.checkWinner(Value.USER_VALUE)) {
                System.out.println("Nguoi choi thang!");
                break;
            }

            System.out.println("Buoc di thu " + (i + 1) + ":");
            caroAI.nextStep();
            System.out.println();
            if (caroAI.checkWinner(Value.AI_VALUE)) {
                System.out.println("AI thang!");
                break;
            }
        }
    }

    private static void random() {
        x = rand.nextInt(5);
        y = rand.nextInt(5);
    }
}
