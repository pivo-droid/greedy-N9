package greedydp;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class KnapsackTest {

    // тест 1 из задания: жадный и динамика дают одно и то же
    @Test
    void test1() {
        int[] cost = {6, 5, 4, 3};
        int[] value = {30, 24, 20, 14};
        Selection greedy = Greedy.pick(cost, value, 10, Greedy.BEST_RATIO);
        Selection dp = Knapsack.solve(cost, value, 10);
        assertEquals(50, greedy.value);
        assertEquals(50, dp.value);
        assertEquals(10, dp.cost);
        assertArrayEquals(new int[]{0, 2}, dp.indices);
    }

    // тест 2: жадный даёт 18, а динамика находит 23
    @Test
    void test2() {
        int[] cost = {7, 6, 5, 4};
        int[] value = {13, 12, 10, 8};
        Selection greedy = Greedy.pick(cost, value, 12, Greedy.BEST_RATIO);
        Selection dp = Knapsack.solve(cost, value, 12);
        assertEquals(18, greedy.value);
        assertEquals(23, dp.value);
        assertEquals(12, dp.cost);
        assertArrayEquals(new int[]{0, 2}, dp.indices);
    }

    // тест 3: жадный даёт 14, а динамика находит 18
    @Test
    void test3() {
        int[] cost = {6, 5, 4, 3};
        int[] value = {11, 10, 8, 6};
        Selection greedy = Greedy.pick(cost, value, 9, Greedy.BEST_RATIO);
        Selection dp = Knapsack.solve(cost, value, 9);
        assertEquals(14, greedy.value);
        assertEquals(18, dp.value);
        assertEquals(9, dp.cost);
        assertArrayEquals(new int[]{1, 2}, dp.indices);
    }

    @Test
    void nothingFits() {
        Selection dp = Knapsack.solve(new int[]{5, 6}, new int[]{10, 12}, 4);
        assertEquals("0 0", dp.toLine());
    }

    @Test
    void zeroCapacity() {
        Selection dp = Knapsack.solve(new int[]{1, 2}, new int[]{5, 6}, 0);
        assertEquals(0, dp.value);
    }

    @Test
    void noObjects() {
        Selection dp = Knapsack.solve(new int[]{}, new int[]{}, 10);
        assertEquals("0 0", dp.toLine());
    }

    @Test
    void everythingFits() {
        Selection dp = Knapsack.solve(new int[]{1, 2, 3}, new int[]{4, 5, 6}, 6);
        assertEquals(15, dp.value);
        assertArrayEquals(new int[]{0, 1, 2}, dp.indices);
    }

    @Test
    void outputLine() {
        Selection dp = Knapsack.solve(new int[]{7, 6, 5, 4}, new int[]{13, 12, 10, 8}, 12);
        assertEquals("12 23 0 2", dp.toLine());
    }

    // сравниваем с полным перебором всех наборов объектов на случайных данных
    // заодно проверяем, что жадный алгоритм никогда не даёт больше, чем динамика
    @Test
    void randomAgainstBruteForce() {
        Random random = new Random(1);
        for (int t = 0; t < 2000; t++) {
            int n = random.nextInt(9);
            int capacity = random.nextInt(25);
            int[] cost = new int[n];
            int[] value = new int[n];
            for (int i = 0; i < n; i++) {
                cost[i] = random.nextInt(10) + 1;
                value[i] = random.nextInt(30) + 1;
            }

            // перебор: каждое число от 0 до 2^n это набор объектов
            long best = 0;
            for (int mask = 0; mask < (1 << n); mask++) {
                long c = 0;
                long v = 0;
                for (int i = 0; i < n; i++) {
                    if ((mask & (1 << i)) != 0) {
                        c += cost[i];
                        v += value[i];
                    }
                }
                if (c <= capacity && v > best) {
                    best = v;
                }
            }

            Selection dp = Knapsack.solve(cost, value, capacity);
            assertEquals(best, dp.value);
            assertTrue(dp.cost <= capacity);

            // выбранные индексы действительно дают эту пользу и этот расход
            long sumCost = 0;
            long sumValue = 0;
            for (int index : dp.indices) {
                sumCost += cost[index];
                sumValue += value[index];
            }
            assertEquals(dp.cost, sumCost);
            assertEquals(dp.value, sumValue);

            assertTrue(Greedy.pick(cost, value, capacity, Greedy.BEST_RATIO).value <= dp.value);
        }
    }
}
