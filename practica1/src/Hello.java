import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {

        System.out.println("=== Практическая работа №1 ===");
        System.out.println("Студент: Стрельникова Софья Денисовна");
        System.out.println("Группа: БОМ31ПРИ");
        System.out.println("Вариант: 16");
        System.out.println("=============================\n");

        if (args.length > 0) {
            System.out.print("Аргументы запуска: ");
            for (String arg : args) {
                System.out.print(arg + " ");
            }
            System.out.println("\n");
        }

        Scanner scanner = new Scanner(System.in);

        runTask23(args, scanner);
        runTask35(args, scanner);
        runTask45(args, scanner);
        runTask59(args, scanner);

        scanner.close();
        
    }

    private static void runTask23(String[] args, Scanner scanner) {
        System.out.println("--- Задача 23 ---");
        double a, b, c;

        
        if (args.length >= 3) {
            a = Double.parseDouble(args[0]);
            b = Double.parseDouble(args[1]);
            c = Double.parseDouble(args[2]);
            System.out.println("Данные прочитаны из аргументов: A=" + a + ", B=" + b + ", C=" + c);
        } else {
            System.out.print("Введите A: ");
            a = scanner.nextDouble();
            System.out.print("Введите B: ");
            b = scanner.nextDouble();
            System.out.print("Введите C: ");
            c = scanner.nextDouble();
        }

        double temp = c;
        c = b;
        b = a;
        a = temp;

        System.out.println("Новые значения: A=" + a + ", B=" + b + ", C=" + c + "\n");
    }

    private static void runTask35(String[] args, Scanner scanner) {
        System.out.println("--- Задача 35 ---");
        double v, u, t1, t2;

        if (args.length >= 7) { 
            v = Double.parseDouble(args[3]);
            u = Double.parseDouble(args[4]);
            t1 = Double.parseDouble(args[5]);
            t2 = Double.parseDouble(args[6]);
            System.out.println("Данные из аргументов: V=" + v + ", U=" + u + ", T1=" + t1 + ", T2=" + t2);
        } else {
            System.out.print("Введите скорость лодки V (км/ч): ");
            v = scanner.nextDouble();
            System.out.print("Введите скорость течения U (км/ч): ");
            u = scanner.nextDouble();
            System.out.print("Введите время движения по озеру T1 (ч): ");
            t1 = scanner.nextDouble();
            System.out.print("Введите время движения по реке T2 (ч): ");
            t2 = scanner.nextDouble();
        }

        if (v <= 0 || u <= 0 || t1 < 0 || t2 < 0) {
            System.out.println("Ошибка: Скорости и время должны быть неотрицательными числами!\n");
            return;
        }
        if (u >= v) {
            System.out.println("Ошибка: Скорость течения U должна быть меньше скорости лодки V!\n");
            return;
        }

        double s1 = t1 * v; 
        double s2 = t2 * (v - u); 
        double totalS = s1 + s2;

        System.out.println("Общий пройденный путь S = " + totalS + " км\n");
    }

    private static void runTask45(String[] args, Scanner scanner) {
        System.out.println("--- Задача 45 ---");
        int num1, num2, num3;

        if (args.length >= 10) { 
            num1 = Integer.parseInt(args[7]);
            num2 = Integer.parseInt(args[8]);
            num3 = Integer.parseInt(args[9]);
            System.out.println("Данные из аргументов: " + num1 + ", " + num2 + ", " + num3);
        } else {
            System.out.print("Введите три целых числа через пробел: ");
            num1 = scanner.nextInt();
            num2 = scanner.nextInt();
            num3 = scanner.nextInt();
        }

        int positiveCount = 0;
        int negativeCount = 0;

        if (num1 > 0)
            positiveCount++;
        else if (num1 < 0)
            negativeCount++;

        if (num2 > 0)
            positiveCount++;
        else if (num2 < 0)
            negativeCount++;

        if (num3 > 0)
            positiveCount++;
        else if (num3 < 0)
            negativeCount++;

        System.out.println("Положительных чисел: " + positiveCount);
        System.out.println("Отрицательных чисел: " + negativeCount + "\n");
    }

    private static void runTask59(String[] args, Scanner scanner) {
        System.out.println("--- Задача 59 ---");
        int n1, n2, n3, n4;

        if (args.length >= 14) { 
            n1 = Integer.parseInt(args[10]);
            n2 = Integer.parseInt(args[11]);
            n3 = Integer.parseInt(args[12]);
            n4 = Integer.parseInt(args[13]);
            System.out.println("Данные из аргументов: " + n1 + ", " + n2 + ", " + n3 + ", " + n4);
        } else {
            System.out.print("Введите четыре целых числа (одно отличается): ");
            n1 = scanner.nextInt();
            n2 = scanner.nextInt();
            n3 = scanner.nextInt();
            n4 = scanner.nextInt();
        }

        int index = 0;

        if (n1 != n2 && n1 != n3) {
            index = 1;
        } else if (n2 != n1 && n2 != n3) {
            index = 2;
        } else if (n3 != n1 && n3 != n2) {
            index = 3;
        } else if (n4 != n1) {
            index = 4;
        }

        if (index != 0) {
            System.out.println("Порядковый номер отличного числа: " + index + "\n");
        } else {
            System.out.println("Ошибка: Все числа одинаковы.\n");
        }
    }
}
