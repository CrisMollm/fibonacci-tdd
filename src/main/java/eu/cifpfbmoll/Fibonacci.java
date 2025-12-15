package eu.cifpfbmoll;

public class Fibonacci {

    public int calculate(int n) {
        // Validació: Només acceptem enters positius
        if (n < 0) {
            throw new IllegalArgumentException("Només s'accepten enters iguals o majors que zero");
        }

        // Casos base
        if (n <= 1) {
            return n;
        }

        // Càlcul iteratiu per n >= 2
        int previous = 0;
        int current = 1;

        for (int i = 2; i <= n; i++) {
            int next = previous + current;
            previous = current;
            current = next;
        }

        return current;
    }
}