import java.util.Scanner;

public class Main {

    static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    static void fibonacci(int n) {
        long a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            long c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }

    static int ekub(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }

    static long ekuk(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs((long) a / ekub(a, b) * b);
    }

    static boolean tubSon(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MATEMATIK FUNKSIYALAR KUTUBXONASI =====");
            System.out.println("1. Faktorial hisoblash");
            System.out.println("2. Fibonacci ketma-ketligi");
            System.out.println("3. EKUB hisoblash");
            System.out.println("4. EKUK hisoblash");
            System.out.println("5. Tub sonni aniqlash");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Sonni kiriting: ");
                    int n = sc.nextInt();

                    if (n < 0 || n > 20) {
                        System.out.println("Son 0 dan 20 gacha bo'lishi kerak!");
                    } else {
                        System.out.println("Faktorial: " + factorial(n));
                    }
                    break;

                case 2:
                    System.out.print("Nechta element kerak: ");
                    n = sc.nextInt();

                    if (n < 0 || n > 93) {
                        System.out.println("Elementlar soni 0 dan 93 gacha bo'lishi kerak!");
                    } else {
                        fibonacci(n);
                    }
                    break;

                case 3:
                    System.out.print("Birinchi son: ");
                    int a = sc.nextInt();
                    System.out.print("Ikkinchi son: ");
                    int b = sc.nextInt();

                    System.out.println("EKUB: " + ekub(a, b));
                    break;

                case 4:
                    System.out.print("Birinchi son: ");
                    a = sc.nextInt();
                    System.out.print("Ikkinchi son: ");
                    b = sc.nextInt();

                    System.out.println("EKUK: " + ekuk(a, b));
                    break;

                case 5:
                    System.out.print("Sonni kiriting: ");
                    n = sc.nextInt();

                    if (tubSon(n)) {
                        System.out.println(n + " tub son.");
                    } else {
                        System.out.println(n + " tub son emas.");
                    }
                    break;

                case 0:
                    System.out.println("Dastur yakunlandi!");
                    sc.close();
                    return;

                default:
                    System.out.println("Noto'g'ri tanlov!");
            }
        }
    }
}
