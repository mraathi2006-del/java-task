import java.util.Scanner;

abstract class WaterTank {
    abstract void solveWaterTank();
}

class SmartTank extends WaterTank {

    int calculateRefill(int water, int refill) {

        water = water + refill;

        if (water > 100) {
            water = 100;
        }

        return water;
    }

    void solveWaterTank() {

        Scanner sc = new Scanner(System.in);

        int water = sc.nextInt();
        int days = sc.nextInt();
        int consumption = sc.nextInt();
        int threshold = sc.nextInt();
        int refill = sc.nextInt();

        int count = 0;

        for (int i = 1; i <= days; i++) {

            water = water - consumption;

            if (water < 0) {
                water = 0;
            }

            if (water <= threshold) {

                int old = water;

                water = calculateRefill(water, refill);

                if (water > old) {
                    count++;
                }
            }
        }

        System.out.println(water);
        System.out.println(count);
    }
}

class Main {
    public static void main(String[] args) {

        WaterTank w = new SmartTank();

        w.solveWaterTank();
    }
}
