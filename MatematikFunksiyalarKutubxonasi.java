import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 21-topshiriq: Matematik funksiyalar kutubxonasi.
 * Har bir matematik amal alohida metodga ajratilgan.
 */
public class MatematikFunksiyalarKutubxonasi {

    // 1. Faktorial hisoblash: n! = 1 * 2 * ... * n
    public static BigInteger faktorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Manfiy son uchun faktorial aniqlanmagan.");
        }

        BigInteger natija = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            natija = natija.multiply(BigInteger.valueOf(i));
        }
        return natija;
    }

    // 2. Fibonacci ketma-ketligining dastlabki n ta hadini yaratish
    public static List<BigInteger> fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Hadlar soni manfiy bo'lmasligi kerak.");
        }

        List<BigInteger> ketmaKetlik = new ArrayList<>();
        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;

        for (int i = 0; i < n; i++) {
            ketmaKetlik.add(a);
            BigInteger keyingi = a.add(b);
            a = b;
            b = keyingi;
        }
        return ketmaKetlik;
    }

    // 3. EKUB hisoblash — Evklid algoritmi
    public static BigInteger ekub(long a, long b) {
        return BigInteger.valueOf(a).abs().gcd(BigInteger.valueOf(b).abs());
    }

    // 4. EKUK hisoblash
    public static BigInteger ekuk(long a, long b) {
        BigInteger x = BigInteger.valueOf(a).abs();
        BigInteger y = BigInteger.valueOf(b).abs();

        if (x.equals(BigInteger.ZERO) || y.equals(BigInteger.ZERO)) {
            return BigInteger.ZERO;
        }

        return x.divide(x.gcd(y)).multiply(y);
    }

    // 5. Tub sonni aniqlash
    public static boolean tubSonmi(long son) {
        if (son < 2) {
            return false;
        }

        if (son == 2) {
            return true;
        }

        if (son % 2 == 0) {
            return false;
        }

        for (long i = 3; i <= son / i; i += 2) {
            if (son % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Dastur menyusi va foydalanuvchi bilan ishlash
    public static void main(String[] args) {
        Scanner kiritish = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MATEMATIK FUNKSIYALAR KUTUBXONASI =====");
            System.out.println("1. Faktorial hisoblash");
            System.out.println("2. Fibonacci ketma-ketligini yaratish");
            System.out.println("3. EKUB hisoblash");
            System.out.println("4. EKUK hisoblash");
            System.out.println("5. Tub sonni aniqlash");
            System.out.println("0. Dasturdan chiqish");
            System.out.print("Amalni tanlang: ");

            if (!kiritish.hasNextInt()) {
                System.out.println("Xato: menyu uchun butun son kiriting.");
                kiritish.next();
                continue;
            }

            int tanlov = kiritish.nextInt();

            try {
                switch (tanlov) {
                    case 1:
                        System.out.print("Faktoriali hisoblanadigan sonni kiriting: ");
                        int n = kiritish.nextInt();
                        System.out.println(n + "! = " + faktorial(n));
                        break;

                    case 2:
                        System.out.print("Fibonacci hadlari sonini kiriting: ");
                        int hadlar = kiritish.nextInt();
                        System.out.println("Fibonacci ketma-ketligi: " + fibonacci(hadlar));
                        break;

                    case 3:
                        System.out.print("Birinchi sonni kiriting: ");
                        long a1 = kiritish.nextLong();
                        System.out.print("Ikkinchi sonni kiriting: ");
                        long b1 = kiritish.nextLong();
                        System.out.println("EKUB = " + ekub(a1, b1));
                        break;

                    case 4:
                        System.out.print("Birinchi sonni kiriting: ");
                        long a2 = kiritish.nextLong();
                        System.out.print("Ikkinchi sonni kiriting: ");
                        long b2 = kiritish.nextLong();
                        System.out.println("EKUK = " + ekuk(a2, b2));
                        break;

                    case 5:
                        System.out.print("Tekshiriladigan sonni kiriting: ");
                        long son = kiritish.nextLong();
                        if (tubSonmi(son)) {
                            System.out.println(son + " — tub son.");
                        } else {
                            System.out.println(son + " — tub son emas.");
                        }
                        break;

                    case 0:
                        System.out.println("Dastur yakunlandi.");
                        kiritish.close();
                        return;

                    default:
                        System.out.println("Bunday tanlov mavjud emas. Qayta urinib ko'ring.");
                }
            } catch (IllegalArgumentException xato) {
                System.out.println("Xato: " + xato.getMessage());
            } catch (java.util.InputMismatchException xato) {
                System.out.println("Xato: sonni to'g'ri kiriting.");
                kiritish.nextLine();
            }
        }
    }
}
