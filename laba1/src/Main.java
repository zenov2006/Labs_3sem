public class Main {

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println("Простые числа от 2 до 100:");
        for (int i = 2; i <= 100; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
        System.out.println("\nДополнительные тесты:");
        int[] testNumbers = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 17, 23, 29};
        for (int number : testNumbers) {
            System.out.println(number + " - простое: " + isPrime(number));
        }
        if (args.length > 0) {
            System.out.println("\nПроверка аргументов командной строки:");
            for (String arg : args) {
                try {
                    int number = Integer.parseInt(arg);
                    System.out.println(number + " - простое: " + isPrime(number));
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: '" + arg + "' не является целым числом.");
                }
            }
        } else {
            System.out.println("\nАргументы командной строки не переданы.");
        }
    }
}
