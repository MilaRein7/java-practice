package arrays.basics;

public class ArrayStatistics {
    public static void main(String[] args) {
        int[] numbers = {8, 3, 6, 1, 9, 2};
        int min = numbers[0];
        int sum = 0;
        int count = 0;

        for (int value : numbers) {
            if (value < min) {
                min = value;
            }

            if (value % 2 == 0) {
                sum += value;
            }

            if (value > 5) {
                count++;
            }
        }
        System.out.println("Минимальный элемент = " + min);
        System.out.println("Сумма четных чисел: " + sum);
        System.out.println("Количество чисел больше 5 = " + count);

    }
}


// Найти минимальный элемент, посчитать сумму только четных чисел и количество элементов больше 5.