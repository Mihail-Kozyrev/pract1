import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //задание 1
        System.out.println("Hello world");
        System.out.println("Mikhail");
//задание 2
        System.out.println("Введите число a:");
        int a = scanner.nextInt();
        System.out.println("Введите число b:");
        int b = scanner.nextInt();
        int sum = a + b;
        System.out.println("Сумма чисел: " + sum);
//задание 3
        int[] numbers = {5, 3, 8, 2, 7};
        int s = 0;
        for (int i = 0; i < 5; i++) {
            System.out.println("i=" + i + " sum=" + s);
            //System.out.println();
            s = s + numbers[i];
        }
        //задание 4
        // Ввод размера массива
        System.out.print("Введите количество чисел: ");
        int size = scanner.nextInt();

        // Создание массива
        int[] numbers1 = new int[size];

        // Ввод элементов массива с помощью do-while
        System.out.println("Введите " + size + " чисел:");
        int i = 0;
        do {
            System.out.print("Число " + (i + 1) + ": ");
            numbers1[i] = scanner.nextInt();
            i++;
        } while (i < size);

        // Вычисление суммы с помощью while
        int sum1 = 0;
        int j = 0;
        while (j < size) {
            sum1 += numbers[j];
            j++;
        }

        // Поиск максимального и минимального элемента
        int max = numbers[0];
        int min = numbers[0];

        for (int k = 1; k < size; k++) {
            if (numbers[k] > max) {
                max = numbers[k];
            }
            if (numbers[k] < min) {
                min = numbers[k];
            }
        }

        // Вывод результатов
        System.out.println("\nРезультаты:");
        System.out.println("Сумма всех элементов: " + sum1);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);

        scanner.close();
        //задание 5
        for (int z = 0; z < args.length; z++) {
            System.out.println(args[z]);
        }
        //задание 6
        for (int n = 1; n <= 10; n++) { //цикл от 1 до 10
            double h = 0; //создаем переменную для суммы
            for (int k = 1; k <= n; k++) {
                h += 1.0 / k;
            }
            System.out.printf("H(%d) = %.4f%n", n, h); //выводим результат
            // где:
            // "H(" - просто текст
            // %d - заменяется на число i
            // ") = " - просто текст
            // %.4f - заменяется на число s с 4 знаками после запятой
            // %n - перенос строки
        }
        //задание 7
        int num = 5;
        long result = 1;

        for (int t = 1; t <= num; t++) {
            result = result * t;
        }

        System.out.println("Факториал " + num + " = " + result);
    }
}