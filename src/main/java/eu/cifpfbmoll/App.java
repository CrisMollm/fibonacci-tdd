package eu.cifpfbmoll;

public class App {

    public static void main(String[] args) {
        // Comprovar que ens passen un argument
        if (args.length != 1) {
            System.err.println("Ús: java -jar fibonacci-tdd-1.0-SNAPSHOT.jar <n>");
            System.exit(1);
        }

        int n;
        try {
            // Intentar convertir l'argument a enter
            n = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.err.println("Error: El paràmetre ha de ser un número enter");
            System.exit(2);
            return;
        }

        // Comprovar si és negatiu abans de cridar a la lògica (opcional, ja ho fa la classe,
        // però aquí podem donar un missatge més amigable)
        if (n < 0) {
            System.err.println("Error: El paràmetre ha de ser major o igual que 0");
            System.exit(2);
        }

        // Executar la lògica
        Fibonacci fib = new Fibonacci();
        try {
            System.out.println(fib.calculate(n));
        } catch (Exception e) {
            System.err.println("Error inesperat: " + e.getMessage());
        }
    }
}