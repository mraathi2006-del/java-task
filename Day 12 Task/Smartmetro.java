import java.util.Scanner;

abstract class Metro {
    abstract void solveMetro();
}

class MetroSystem extends Metro {

    void solveMetro() {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        double total = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            int age = sc.nextInt();
            int distance = sc.nextInt();
            int peak = sc.nextInt();

            double fare = distance * 10;

            if (age < 12) {
                fare = fare * 0.50;
                count++;
            }
            else if (age >= 60) {
                fare = fare * 0.70;
                count++;
            }

            if (peak == 1) {
                fare = fare * 1.10;
            }

            total += fare;
        }

        System.out.printf("%.2f%n", total);
        System.out.println(count);
    }
}

class Main {
    public static void main(String[] args) {

        Metro m = new MetroSystem();

        m.solveMetro();
    }
}

