package languages.lab4.DepositProject;

import java.util.Scanner;

public class Main {
    private static final int P_INDEX = 0;
    private static final int R_INDEX = 1;
    private static final int N_INDEX = 2;
    private static final int T_INDEX = 3;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean needsExit = false;
        while (!needsExit) {
            printMenu();
            int choice = getValidIntChoice(scan);
            switch (choice) {
                case 1:
                    double[] parameters = InputParams(scan);
                    performCalculations(parameters);
                    break;
                case 2:
                    printProgramInfo();
                    break;
                case 3:
                    printDeveloperInfo();
                    break;
                case 4:
                    demoArray(scan);
                    break;
                case 5:
                    demoEqualsAndHashCode();
                    break;
                case 6:
                    demoValidation();
                    break;
                case 7:
                    System.out.println("Выход из программы...");
                    needsExit = true;
                    break;
            }
        }
    }


    private static void printMenu() {
        System.out.println("-----МЕНЮ-----");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Демонстрация массива вкладов (полиморфизм)");
        System.out.println("5. Демонстрация equals() и hashCode()");
        System.out.println("6. Демонстрация проверки параметров");
        System.out.println("7. Выход");
    }

    private static int getValidIntChoice(Scanner scan) {
        while (true) {
            if (scan.hasNextInt()) {
                int choice = scan.nextInt();
                if (choice >= 1 && choice <= 7) {
                    return choice;
                } else {
                    System.out.println("Ошибка! Введите число от 1 до 7");
                }
            } else {
                System.out.println("Ошибка! Введите целое число");
                scan.next();
            }
        }
    }

    private static double getValidDouble(Scanner scan, String prompt, boolean strictlyPositive) {
        System.out.println(prompt);
        while (true) {
            if (scan.hasNextDouble()) {
                double value = scan.nextDouble();
                if (value <= 0 && strictlyPositive) {
                    System.out.println("Значение должно быть положительным!");
                } else if (!strictlyPositive && value < 0) {
                    System.out.println("Значение не должно быть отрицательным!");
                } else {
                    return value;
                }
            } else {
                System.out.println("Ошибка! Введите число");
                scan.next();
            }
        }
    }

    private static double[] InputParams(Scanner scan) {
        double[] params = new double[4];
        params[P_INDEX] = getValidDouble(scan, "Введите начальную сумму вклада", false);
        params[R_INDEX] = getValidDouble(scan, "Введите годовой процент (в десятичном виде)", false);
        params[N_INDEX] = getValidDouble(scan, "Введите количество начислений в год", true);
        params[T_INDEX] = getValidDouble(scan, "Введите срок вклада в годах", true);
        return params;
    }

    private static void printProgramInfo() {
        System.out.println("-----Информация о программе-----");
        System.out.println("Вычисляет сложные проценты по формуле:");
        System.out.println("A = P * (1 + r / n) ^ (n * t), где");
        System.out.println("P - начальная сумма");
        System.out.println("r - годовая процентная ставка в виде десятичной дроби");
        System.out.println("n - количество начислений процентов в год");
        System.out.println("t - общий срок вклада в годах");
    }

    private static void printDeveloperInfo() {
        System.out.println("-----Информация о разработчике-----");
        System.out.println("Выполнено ЕБ из 911!!");
    }

    private static void performCalculations(double[] params) {
        double P = params[P_INDEX];
        double r = params[R_INDEX];
        double n = params[N_INDEX];
        double t = params[T_INDEX];
        double A = P * Math.pow((1 + r / n), (n * t));
        System.out.println("Ваши накопления через " + t + " лет будут равны " + A);
    }


    private static void demoArray(Scanner scan) {
        System.out.println("-----Демонстрация массива вкладов (полиморфизм)-----");

        Deposit demo = new CompoundDeposit(10000, 0.1, 2, 12);
        System.out.println("Переменная родительского типа: " + demo);
        System.out.println();

        Deposit[] deposits = new Deposit[6];
        deposits[0] = new SimpleDeposit(10000, 0.1, 2, "RUB");
        deposits[1] = new SimpleDeposit(20000, 0.05, 3, "USD");
        deposits[2] = new CompoundDeposit(10000, 0.1, 2, 12);
        deposits[3] = new CompoundDeposit(10000, 0.1, 2, 4);
        deposits[4] = new ReplenishableDeposit(10000, 0.1, 2, 1000);
        deposits[5] = new ReplenishableDeposit(5000, 0.08, 3, 500);

        double totalSum = 0;
        System.out.println("=== Массив вкладов ===\n");
        for (Deposit d : deposits) {
            double finalAmount = d.calculateFinalAmount(); // полиморфный вызов
            System.out.println(d); // toString()
            System.out.println("  Итоговая сумма: " + String.format("%.2f", finalAmount));
            System.out.println();
            totalSum += finalAmount;
        }
        System.out.println("Общая сумма всех вкладов: " + String.format("%.2f", totalSum));
    }

    private static void demoEqualsAndHashCode() {
        System.out.println("-----Демонстрация equals() и hashCode()-----");

        Deposit d1 = new CompoundDeposit(10000, 0.1, 2, 12);
        Deposit d2 = new CompoundDeposit(10000, 0.1, 2, 12);
        Deposit d3 = new CompoundDeposit(10000, 0.1, 2, 4);

        System.out.println("d1: " + d1);
        System.out.println("d2: " + d2);
        System.out.println("d3: " + d3);
        System.out.println();
        System.out.println("d1.equals(d2): " + d1.equals(d2)); // true — одинаковые поля
        System.out.println("d1.equals(d3): " + d1.equals(d3)); // false — разное n
        System.out.println();
        System.out.println("hashCode d1: " + d1.hashCode());
        System.out.println("hashCode d2: " + d2.hashCode());
        System.out.println("hashCode d3: " + d3.hashCode());
        System.out.println();
        System.out.println("Пояснение: d1 и d2 равны, поэтому hashCode одинаковый.");
        System.out.println("d3 отличается полем compoundsPerYear, поэтому hashCode другой.");
    }

    private static void demoValidation() {
        System.out.println("-----Демонстрация проверки параметров-----");

        System.out.println("\n1) Создаём вклад с отрицательной суммой:");
        Deposit bad1 = new Deposit(-100, 0.1, 2);
        System.out.println("Результат: " + bad1);

        System.out.println("\n2) Создаём вклад с отрицательной ставкой:");
        Deposit bad2 = new Deposit(1000, -0.5, 2);
        System.out.println("Результат: " + bad2);

        System.out.println("\n3) Создаём CompoundDeposit с n=0:");
        Deposit bad3 = new CompoundDeposit(1000, 0.1, 2, 0);
        System.out.println("Результат: " + bad3);

        System.out.println("\n4) Создаём ReplenishableDeposit с отрицательным пополнением:");
        Deposit bad4 = new ReplenishableDeposit(1000, 0.1, 2, -500);
        System.out.println("Результат: " + bad4);

        System.out.println("\nПояснение: при некорректных параметрах выводится сообщение");
        System.out.println("об ошибке и устанавливается значение по умолчанию.");
    }
}