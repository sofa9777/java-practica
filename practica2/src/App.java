import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        System.out.println("=== Практическая работа №2 ===");
        System.out.println("Студент: Стрельникова Софья Денисовна");
        System.out.println("Группа: БОМ31ПРИ");
        System.out.println("Вариант: 16");
        System.out.println("=============================\n");

        Scanner scanner = new Scanner(System.in);

        task58(scanner);
        task105(scanner);
        task115(scanner);
        task145(scanner);
        task205(scanner);
        task245(scanner);

        scanner.close();
    }

    public static void task58(Scanner scanner) {
        System.out.println("--- Задача 58 ---");
        System.out.print("Введите три целых числа через пробел: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        int resultIndex = findUniqueIndex(a, b, c);
        System.out.println("Порядковый номер отличного числа: " + resultIndex + "\n");
    }

    private static int findUniqueIndex(int a, int b, int c) {
        
        if (a != b && a != c)
            return 1;
        if (b != a && b != c)
            return 2;
        return 3;
    }

    public static void task105(Scanner scanner) {
        System.out.println("--- Задача 105 ---");
        System.out.print("Введите целое число N (> 2): ");
        int n = scanner.nextInt();

        
        if (n <= 2) {
            throw new IllegalArgumentException("Ошибка: N должно быть строго больше 2!");
        }

        int[] sequence = generateSequence(n);
        System.out.print("Последовательность элементов: ");
        for (int val : sequence) {
            System.out.print(val + " ");
        }
        System.out.println("\n");
    }

    private static int[] generateSequence(int n) {
        int[] a = new int[n];
        
        a[0] = 1;
        a[1] = 2;
        a[2] = 3;

        for (int i = 3; i < n; i++) {
            a[i] = a[i - 1] + a[i - 2] - 2 * a[i - 3];
        }
        return a;
    }

    public static void task115(Scanner scanner) {
        System.out.println("--- Задача 115 ---");
        System.out.print("Введите число N (степень двойки, N > 0): ");
        int n = scanner.nextInt();

        
        if (n <= 0) {
            throw new IllegalArgumentException("Ошибка: Число должно быть больше нуля!");
        }

        int k = calculatePowerOfTwo(n);
        System.out.println("Показатель степени K = " + k + "\n");
    }

    private static int calculatePowerOfTwo(int n) {
        int k = 0;
        while (n > 1) {
            n = n / 2;
            k++;
        }
        return k;
    }

    public static void task145(Scanner scanner) {
        System.out.println("--- Задача 145 ---");
        System.out.print("Введите количество деталей N: ");
        int n = scanner.nextInt();

        double maxDensity = -1.0;
        int maxDensityIndex = -1;

        for (int i = 1; i <= n; i++) {
            System.out.print("Введите массу и объем для детали №" + i + " через пробел: ");
            double m = scanner.nextDouble();
            double v = scanner.nextDouble();

            if (v <= 0 || m <= 0) {
                System.out.println("Ошибка: Масса и объем должны быть положительными!");
                i--;
                continue;
            }

            double currentDensity = m / v;
            if (currentDensity > maxDensity) {
                maxDensity = currentDensity;
                maxDensityIndex = i;
            }
        }

        System.out.println("Деталь с максимальной плотностью: №" + maxDensityIndex);
        System.out.println("Максимальная плотность: " + maxDensity + "\n");
    }

    public static void task205(Scanner scanner) {
        System.out.println("--- Задача 205 ---");
        System.out.print("Введите размер массива N: ");
        int n = scanner.nextInt();

        int[] array = new int[n];
        System.out.print("Введите элементы массива через пробел: ");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        int result = findMinLocalMaximum(array);

        if (result == Integer.MAX_VALUE) {
            System.out.println("Локальных максимумов не найдено.\n");
        } else {
            System.out.println("Минимальный локальный максимум: " + result + "\n");
        }
    }

    
    private static int findMinLocalMaximum(int[] a) {
        return findMinLocalMaximum(a, 0, a.length - 1);
    }

    
    private static int findMinLocalMaximum(int[] a, int from, int to) {
        int minLocalMax = Integer.MAX_VALUE;

        for (int i = from; i <= to; i++) {
            boolean isLeftOk = (i == 0 || a[i] > a[i - 1]);
            boolean isRightOk = (i == a.length - 1 || a[i] > a[i + 1]);

            if (isLeftOk && isRightOk) {
                if (a[i] < minLocalMax) {
                    minLocalMax = a[i];
                }
            }
        }
        return minLocalMax;
    }

    public static void task245(Scanner scanner) {
        System.out.println("--- Задача 245 ---");
        System.out.print("Введите размер массива N: ");
        int n = scanner.nextInt();

        int[] array = new int[n];
        System.out.print("Введите элементы массива через пробел: ");
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        reverseBetweenMinMax(array);

        System.out.print("Массив после перестановки: ");
        for (int val : array) {
            System.out.print(val + " ");
        }
        System.out.println("\n=============================");
    }

    private static void reverseBetweenMinMax(int[] a) {
        if (a.length <= 1)
            return;

        int minIdx = 0;
        int maxIdx = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[minIdx])
                minIdx = i;
            if (a[i] > a[maxIdx])
                maxIdx = i;
        }

        int start = Math.min(minIdx, maxIdx);
        int end = Math.max(minIdx, maxIdx);

        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }
    }
}
