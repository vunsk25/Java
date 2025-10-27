import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int number;

        System.out.println("Введите натуральные числа по одному на каждой строке. Для завершения введите 0.");

        while (true) {
            // Проверяем, есть ли следующая целочисленная запись
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
                if (number == 0) {
                    break; // Завершаем цикл, если введено 0
                }
                if (number < 0) {
                    System.out.println("Пожалуйста, введите только натуральные числа (или 0 для завершения).");
                    continue;
                }
                sum += number; // Добавляем число к сумме
            } else {
                System.out.println("Некорректный ввод. Пожалуйста, введите число.");
                scanner.next(); // Очищаем некорректный ввод из сканера
            }
        }

        System.out.println("Сумма введенных чисел: " + sum);
        scanner.close();
    }
}