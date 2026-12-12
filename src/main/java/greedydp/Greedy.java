package greedydp;

import java.util.Arrays;

// жадный выбор объектов: сортируем по правилу и берём каждый объект, если он ещё помещается
// сложность по времени O(n log n) из-за сортировки, потом один проход за O(n)
// память O(n)
// жадный выбор быстрый, но не всегда даёт лучший ответ
public class Greedy {

    // правила сортировки
    public static final int MIN_COST = 0;
    public static final int MAX_VALUE = 1;
    public static final int BEST_RATIO = 2;

    public static Selection pick(int[] cost, int[] value, int capacity, int rule) {
        int n = cost.length;

        // сортируем не сами данные, а номера объектов
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> compare(cost, value, rule, a, b));

        // идём по порядку и берём объект, если он помещается, а если нет, просто пропускаем
        boolean[] taken = new boolean[n];
        long totalCost = 0;
        long totalValue = 0;
        for (int index : order) {
            if (totalCost + cost[index] <= capacity) {
                taken[index] = true;
                totalCost += cost[index];
                totalValue += value[index];
            }
        }
        return new Selection(totalCost, totalValue, taken);
    }

    // решает, какой из двух объектов (a или b) идёт раньше, отрицательное число значит a раньше
    private static int compare(int[] cost, int[] value, int rule, int a, int b) {
        if (rule == MIN_COST) {
            if (cost[a] != cost[b]) {
                return Integer.compare(cost[a], cost[b]);
            }
        } else if (rule == MAX_VALUE) {
            // большая польза идёт раньше
            if (value[a] != value[b]) {
                return Integer.compare(value[b], value[a]);
            }
        } else {
            // отношение польза / расход сравниваем без деления, перемножением крест-накрест
            // value[a] / cost[a] > value[b] / cost[b] то же самое, что value[a] * cost[b] > value[b] * cost[a]
            long left = (long) value[a] * cost[b];
            long right = (long) value[b] * cost[a];
            if (left != right) {
                return Long.compare(right, left);
            }
        }

        // при равных ключах: меньший расход, потом меньший индекс
        if (cost[a] != cost[b]) {
            return Integer.compare(cost[a], cost[b]);
        }
        return Integer.compare(a, b);
    }
}
