import java.util.Scanner;
public class pr1 {
    public static void main(String[] args) {
        // Инициализация массива как в Си
        int[] numbers = {5, 10, 15, 20, 25, 30};
        int sum = 0;

        // Вычисление суммы элементов
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Вычисление среднего арифметического
        double average = (double) sum / numbers.length;

        // Вывод результатов
        System.out.println("Массив: " + java.util.Arrays.toString(numbers));
        System.out.println("Сумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + average);
        System.out.printf("Среднее арифметическое (форматированное): %.2f\n", average);
    }
}
//Задание 2

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        // Ввод массива с помощью цикла while
        System.out.println("Введите элементы массива:");
        int i = 0;
        while (i < size) {
            System.out.print("Элемент " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            i++;
        }

        // Вычисление суммы с помощью цикла do while
        int sum = 0;
        int j = 0;
        do {
            sum += numbers[j];
            j++;
        } while (j < size);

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
        System.out.println("Массив: " + java.util.Arrays.toString(numbers));
        System.out.println("Сумма элементов: " + sum);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);
        System.out.println("Среднее арифметическое: " + (double) sum / size);

        scanner.close();
    }
