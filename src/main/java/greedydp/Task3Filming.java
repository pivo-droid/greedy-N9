package greedydp;

import java.util.Scanner;

// задание 3: съёмочная техника в пределах массы багажа, жадный алгоритм и рюкзак 0/1
// формат ввода: n W, потом n строк: расход польза
// формат вывода: две строки, сначала жадный результат, потом результат динамики
// в каждой строке: общий расход, общая польза и индексы выбранных объектов по возрастанию
// жадный: время O(n log n), память O(n)
// динамика: время O(n * W), память O(n * W)
public class Task3Filming {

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

        // жадный: сортировка по убыванию отношения польза/расход
        System.out.println(Greedy.pick(cost, value, capacity, Greedy.BEST_RATIO).toLine());
        System.out.println(Knapsack.solve(cost, value, capacity).toLine());
    }
}
