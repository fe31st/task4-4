public class Main {

    static double calc() {
        double y = Math.sqrt(99);
        for (int i = 96; i >= 3; i -= 3) {
            y = Math.sqrt(i + y);
        }
        return y;
    }

    public static void main(String[] args) {
        double res = calc();
        System.out.printf("y = %.6f%n", res);
    }
}