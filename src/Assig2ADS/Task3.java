package Assig2ADS;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество операций: ");
        int n = sc.nextInt();

        Deque<Integer> shelf = new ArrayDeque<>();
        StringBuilder result = new StringBuilder();// чтобы удобно собрать вывод

        System.out.println("Введите операции:");


        for (int i = 0; i < n; i++) {
            int command = sc.nextInt();

            if (command == 1) {
                int disk = sc.nextInt();
                shelf.addFirst(disk);
            } else if (command == 2) {
                int disk = sc.nextInt();
                shelf.addLast(disk);
            } else if (command == 3) {
                result.append(shelf.removeFirst()).append(" ");
            } else if (command == 4) {
                result.append(shelf.removeLast()).append(" ");
            }
        }

        System.out.println("Результат:");
        System.out.println(result.toString().trim());

        sc.close();
    }
}