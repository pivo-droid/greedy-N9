package greedydp;

import java.util.Scanner;

// задание 1: размещение приборов при ограничении объёма, три жадные стратегии
// формат ввода: n W, потом n строк: расход польза
// формат вывода: три строки по стратегиям (меньший расход, большая польза, польза/расход)
// в каждой строке: общий расход, общая польза и индексы выбранных приборов по возрастанию
// сложность каждой стратегии O(n log n), память O(n)
public class Task1Devices {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int capacity = scanner.nextInt();

        int[] cost = new int[n];
        int[] value = new int[n];
        for (int i = 0; i < n; i++) {
            cost[i] = scanner.nextInt();
            value[i] = scanner.nextInt();
        }

        System.out.println(Greedy.pick(cost, value, capacity, Greedy.MIN_COST).toLine());
        System.out.println(Greedy.pick(cost, value, capacity, Greedy.MAX_VALUE).toLine());
        System.out.println(Greedy.pick(cost, value, capacity, Greedy.BEST_RATIO).toLine());
    }
}
