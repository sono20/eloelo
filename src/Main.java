public class Main {
    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        printBanner();
        for (int i = 0; i < 3; i++) {
            greet("User " + i);
        }
        int result = add(10, 20);
        System.out.println("Suma: " + result);
        goodbye();
    }

    private void printBanner() {
        System.out.println("================");
        System.out.println("  Projekt eloelo");
        System.out.println("================");
    }

    private void greet(String name) {
        System.out.println("Cześć, " + name);
    }

    public int add(int a, int b) {
        return a + b;
    }

    private void goodbye() {
        System.out.println("Koniec programu");
    }

    // Poniżej przykładowe metody pomocnicze
    private boolean isEven(int x) {
        return x % 2 == 0;
    }

    private void testEven() {
        for (int i = 0; i < 5; i++) {
            System.out.println(i + " parzysta? " + isEven(i));
        }
    }

    private String repeat(String s, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    private void demoRepeat() {
        String r = repeat("elo", 3);
        System.out.println(r);
    }


}
