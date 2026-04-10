package Assig2ADS;

import java.util.Scanner;

public class Task6 {

    // метод heapify делает поддерево max heap
    public static void heapify(int[] arr, int n, int i) {
        int largest = i;      // сначала считаем, что самый большой - это текущий элемент
        int left = 2 * i + 1; // левый ребенок
        int right = 2 * i + 2; // правый ребенок

        // если левый ребенок существует и больше текущего
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // если правый ребенок существует и больше текущего
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // если самый большой элемент не текущий
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // после обмена продолжаем восстанавливать кучу ниже
            heapify(arr, n, largest);
        }
    }

    // строим max heap из обычного массива
    public static void buildMaxHeap(int[] arr) {
        int n = arr.length;

        // начинаем с последнего внутреннего узла
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    // вывод массива
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

            if (i != arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        buildMaxHeap(arr);

        System.out.println("Результат (массив после построения Max Heap):");
        printArray(arr);

        sc.close();
    }
}