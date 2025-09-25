/**
 * Клас для роботи з числами Фібоначчі.
 */
class FibonacciNumber {
    private int index;
    private long value;

    /**
     * Конструктор класу.
     * @param index Номер числа в послідовності
     */
    public FibonacciNumber(int index) {
        this.index = index;
        this.value = calculateFibonacci(index);
    }

    /**
     * Обчислює число Фібоначчі за номером.
     * @param n Номер числа
     * @return Значення числа Фібоначчі
     */
    private long calculateFibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1 || n == 2) return 1;
        long a = 1, b = 1;
        for (int i = 3; i <= n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }

    /**
     * Повертає номер числа.
     * @return Номер числа
     */
    public int getIndex() {
        return index;
    }

    /**
     * Повертає значення числа.
     * @return Значення числа Фібоначчі
     */
    public long getValue() {
        return value;
    }

    /**
     * Перевіряє, чи можна представити число у вигляді w^2 + 1.
     * @return true, якщо число можна представити як w^2 + 1, інакше false
     */
    public boolean isW2Plus1() {
        long w2 = value - 1;
        long w = (long) Math.sqrt(w2);
        return w * w == w2 && w >= 0;
    }
}

/**
 * Головний клас для запуску програми.
 */
public class Main {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Введіть кількість чисел Фібоначчі (N): ");
        int n = scanner.nextInt();

        FibonacciNumber[] numbers = new FibonacciNumber[n];
        System.out.print("Числа Фібоначчі: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = new FibonacciNumber(i + 1);
            System.out.print(numbers[i].getValue() + (i < n - 1 ? ", " : ""));
        }
        System.out.println("\n");

        System.out.println("Числа Фібоначчі, які можна представити у вигляді w^2 + 1:");
        boolean found = false;
        for (FibonacciNumber num : numbers) {
            if (num.isW2Plus1()) {
                long w = (long) Math.sqrt(num.getValue() - 1);
                System.out.println(num.getValue() + " = " + w + "^2 + 1");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Такі числа відсутні.");
        }
        scanner.close();
    }
}