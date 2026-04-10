package Assig2ADS;

import java.util.ArrayList;
import java.util.Scanner;

public class TAsk2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        // заполняем список
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            String command = sc.next();

            if (command.equals("Insert")) {
                int x = sc.nextInt();
                int y = sc.nextInt();

                list.add(x, y); // вставка по индексу
            } else if (command.equals("Delete")) {
                int x = sc.nextInt(); //ин
                list.remove(x); //\удаление поиндексу
            }
        }
        /////////// вывод списка
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));

            if (i != list.size() - 1) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}