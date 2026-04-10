package Assig2ADS;

import java.util.Scanner;

public class Task5 {

    // метод считает, сколько студентов не смогут поесть
    public static int countStudentsUnableToEat(int[] students, int[] samsas) {
        int zeroCount = 0; // сколько студентов хотят 0
        int oneCount = 0;  // сколько студентов хотят 1

        // считаем количество студентов каждого типа
        for (int i = 0; i < students.length; i++) {
            if (students[i] == 0) {
                zeroCount++;
            } else {
                oneCount++;
            }
        }

        // идем по всем samsa сверху вниз
        for (int i = 0; i < samsas.length; i++) {

            // если текущая samsa типа 0
            if (samsas[i] == 0) {
                // если никто из студентов уже не хочет 0,
                // значит оставшиеся студенты не смогут поесть
                if (zeroCount == 0) {
                    return oneCount;
                }
                zeroCount--;
            }

            // если текущая samsa типа 1
            else {
                // если никто уже не хочет 1
                if (oneCount == 0) {
                    return zeroCount;
                }
                oneCount--;
            }
        }
        // если дошли до конца, значит все смогли поесть
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество студентов: ");
        int n = sc.nextInt();

        int[] students = new int[n];
        int[] samsas = new int[n];

        System.out.println("Введите предпочтения студентов (0 или 1):");
        for (int i = 0; i < n; i++) {
            students[i] = sc.nextInt();
        }

        System.out.println("Введите типы samsa в стеке сверху вниз (0 или 1):");
        for (int i = 0; i < n; i++) {
            samsas[i] = sc.nextInt();
        }

        int result = countStudentsUnableToEat(students, samsas);

        System.out.println("Результат:");
        System.out.println(result);

        sc.close();
    }
}