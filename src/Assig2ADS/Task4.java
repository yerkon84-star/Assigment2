package Assig2ADS;

import java.util.Scanner;
import java.util.Stack;

public class Task4 {

    // вставляет элемент в самый низ стека
    public static void insertAtBottom(Stack<Integer> stack, int value) {
        if (stack.isEmpty()) {
            stack.push(value);
            return;
        }

        int top = stack.pop();
        insertAtBottom(stack, value);
        stack.push(top);
    }

    // переворачивает стек рекурсией
    public static void reverseStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int top = stack.pop();
        reverseStack(stack);
        insertAtBottom(stack, top);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество элементов стека: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Введите элементы стека (сверху вниз):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Stack<Integer> stack = new Stack<>();

        // кладем в стек с конца, чтобы первый введенный элемент был вершиной
        for (int i = n - 1; i >= 0; i--) {
            stack.push(arr[i]);
        }

        reverseStack(stack);

        System.out.println("Результат (перевернутый стек):");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            if (!stack.isEmpty()) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}