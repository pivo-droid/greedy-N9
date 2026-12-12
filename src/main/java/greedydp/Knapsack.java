package greedydp;

// задача о рюкзаке 0/1 динамическим программированием, всегда даёт лучший ответ
// состояние: dp[i][w] это максимальная польза, которую можно набрать из первых i объектов при расходе не больше w
// начальные значения: dp[0][w] = 0, из нуля объектов пользы нет
// переход: объект i либо не берём, тогда dp[i-1][w], либо берём, тогда dp[i-1][w - расход] + польза, выбираем большее
// время O(n * W), где n число объектов, а W ограничение по расходу
// память O(n * W), потому что таблицу целиком храним, чтобы восстановить выбранные индексы
// если индексы не нужны, хватило бы одной строки таблицы и памяти O(W)
public class Knapsack {

    public static Selection solve(int[] cost, int[] value, int capacity) {
        int n = cost.length;

        long[][] dp = new long[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                // вариант 1: объект i не берём
                dp[i][w] = dp[i - 1][w];

                // вариант 2: берём, если он помещается
                if (cost[i - 1] <= w) {
                    long withItem = dp[i - 1][w - cost[i - 1]] + value[i - 1];
                    if (withItem > dp[i][w]) {
                        dp[i][w] = withItem;
                    }
                }
            }
        }

        // восстанавливаем выбранные объекты с конца
        // если польза в строке i стала больше, чем в строке i - 1, значит объект i брали
        boolean[] taken = new boolean[n];
        int w = capacity;
        long totalCost = 0;
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                taken[i - 1] = true;
                w -= cost[i - 1];
                totalCost += cost[i - 1];
            }
        }

        return new Selection(totalCost, dp[n][capacity], taken);
    }
}
