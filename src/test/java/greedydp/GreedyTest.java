package greedydp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GreedyTest {

    // тест A из задания, ограничение 10
    private final int[] costA = {6, 5, 4, 3};
    private final int[] valueA = {30, 24, 20, 14};

    // тест B из задания, ограничение 12
    private final int[] costB = {7, 6, 5, 4};
    private final int[] valueB = {13, 12, 10, 8};

    // тест C из задания, ограничение 9
    private final int[] costC = {6, 5, 4, 3};
    private final int[] valueC = {11, 10, 8, 6};

    @Test
    void testAMinCost() {
        Selection s = Greedy.pick(costA, valueA, 10, Greedy.MIN_COST);
        assertEquals(34, s.value);
        assertEquals(7, s.cost);
        assertArrayEquals(new int[]{2, 3}, s.indices);
    }

    // объект с индексом 1 не помещается, его пропускаем и берём следующий
    @Test
    void testAMaxValue() {
        Selection s = Greedy.pick(costA, valueA, 10, Greedy.MAX_VALUE);
        assertEquals(50, s.value);
        assertEquals(10, s.cost);
        assertArrayEquals(new int[]{0, 2}, s.indices);
    }

    // у объектов 0 и 2 отношение одинаковое (5), первым идёт тот, у кого меньше расход
    @Test
    void testABestRatio() {
        Selection s = Greedy.pick(costA, valueA, 10, Greedy.BEST_RATIO);
        assertEquals(50, s.value);
        assertArrayEquals(new int[]{0, 2}, s.indices);
    }

    @Test
    void testBAllRules() {
        assertEquals(18, Greedy.pick(costB, valueB, 12, Greedy.MIN_COST).value);
        assertEquals(23, Greedy.pick(costB, valueB, 12, Greedy.MAX_VALUE).value);
        assertEquals(18, Greedy.pick(costB, valueB, 12, Greedy.BEST_RATIO).value);
    }

    @Test
    void testCAllRules() {
        assertEquals(14, Greedy.pick(costC, valueC, 9, Greedy.MIN_COST).value);
        assertEquals(17, Greedy.pick(costC, valueC, 9, Greedy.MAX_VALUE).value);
        assertEquals(14, Greedy.pick(costC, valueC, 9, Greedy.BEST_RATIO).value);
    }

    // тест B по отношению: у объектов 1, 2 и 3 отношение 2, берём по порядку расхода, то есть 3, потом 2
    @Test
    void testBRatioTieBreak() {
        Selection s = Greedy.pick(costB, valueB, 12, Greedy.BEST_RATIO);
        assertArrayEquals(new int[]{2, 3}, s.indices);
        assertEquals(9, s.cost);
    }

    // при полностью равных объектах выбирается меньший индекс
    @Test
    void equalObjectsTakeSmallerIndexFirst() {
        int[] cost = {5, 5, 5};
        int[] value = {10, 10, 10};
        Selection s = Greedy.pick(cost, value, 10, Greedy.BEST_RATIO);
        assertArrayEquals(new int[]{0, 1}, s.indices);
    }

    // ничего не помещается
    @Test
    void nothingFits() {
        Selection s = Greedy.pick(new int[]{5, 6}, new int[]{10, 12}, 4, Greedy.MAX_VALUE);
        assertEquals(0, s.cost);
        assertEquals(0, s.value);
        assertEquals(0, s.indices.length);
        assertEquals("0 0", s.toLine());
    }

    @Test
    void noObjects() {
        Selection s = Greedy.pick(new int[]{}, new int[]{}, 10, Greedy.MIN_COST);
        assertEquals("0 0", s.toLine());
    }

    @Test
    void everythingFits() {
        Selection s = Greedy.pick(new int[]{1, 2, 3}, new int[]{4, 5, 6}, 100, Greedy.MIN_COST);
        assertEquals(6, s.cost);
        assertEquals(15, s.value);
        assertArrayEquals(new int[]{0, 1, 2}, s.indices);
    }

    @Test
    void outputLine() {
        Selection s = Greedy.pick(costA, valueA, 10, Greedy.MIN_COST);
        assertEquals("7 34 2 3", s.toLine());
    }
}
