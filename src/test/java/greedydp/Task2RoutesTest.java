package greedydp;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task2RoutesTest {

    // тест 2 из задания: свободная карта 3 на 3
    @Test
    void freeGrid3x3() {
        assertEquals(6, Task2Routes.countRoutes(new String[]{"...", "...", "..."}));
    }

    // тест 3 из задания: сплошная стена из препятствий
    @Test
    void wallBlocksEverything() {
        assertEquals(0, Task2Routes.countRoutes(new String[]{"...", "###", "..."}));
    }

    // карта 1 на 1 с одной свободной клеткой
    @Test
    void singleCell() {
        assertEquals(1, Task2Routes.countRoutes(new String[]{"."}));
    }

    // карта 3 на 4 из теста 1 задания: всего путей без препятствий 10, через препятствие проходят 6, остаётся 4
    // в самом задании написан ответ 6, но перебор всех путей даёт 4 для этой карты
    @Test
    void map3x4WithObstacle() {
        assertEquals(4, Task2Routes.countRoutes(new String[]{"....", ".#..", "...."}));
    }

    @Test
    void oneRow() {
        assertEquals(1, Task2Routes.countRoutes(new String[]{"....."}));
    }

    @Test
    void oneColumn() {
        assertEquals(1, Task2Routes.countRoutes(new String[]{".", ".", "."}));
    }

    @Test
    void obstacleInOneRow() {
        assertEquals(0, Task2Routes.countRoutes(new String[]{"..#.."}));
    }

    @Test
    void obstacleInOneColumn() {
        assertEquals(0, Task2Routes.countRoutes(new String[]{".", "#", "."}));
    }

    // обходной путь по краю остаётся один
    @Test
    void onlyOneWayAroundObstacles() {
        String[] grid = {
                "..#",
                "#.#",
                "#.."};
        assertEquals(1, Task2Routes.countRoutes(grid));
    }

    // финиш закрыт препятствием
    @Test
    void finishBlocked() {
        assertEquals(0, Task2Routes.countRoutes(new String[]{"..", ".#"}));
    }

    // большая свободная карта: маршрутов столько же, сколько способов выбрать 29 шагов вниз из 58, это 30067266499541040
    // число не помещается в int, но помещается в long
    @Test
    void bigFreeGridFitsLong() {
        String row = ".".repeat(30);
        String[] grid = new String[30];
        for (int i = 0; i < 30; i++) {
            grid[i] = row;
        }
        assertEquals(30067266499541040L, Task2Routes.countRoutes(grid));
    }

    // сравниваем с обычным перебором через рекурсию на случайных маленьких картах
    @Test
    void randomAgainstRecursion() {
        Random random = new Random(1);
        for (int t = 0; t < 2000; t++) {
            int rows = random.nextInt(5) + 1;
            int cols = random.nextInt(5) + 1;
            String[] grid = new String[rows];
            for (int i = 0; i < rows; i++) {
                String line = "";
                for (int j = 0; j < cols; j++) {
                    if (random.nextInt(4) == 0) {
                        line += "#";
                    } else {
                        line += ".";
                    }
                }
                grid[i] = line;
            }
            assertEquals(slowCount(grid, 0, 0), Task2Routes.countRoutes(grid));
        }
    }

    // медленный перебор: из клетки пробуем пойти вправо и вниз
    private long slowCount(String[] grid, int i, int j) {
        if (i >= grid.length || j >= grid[0].length() || grid[i].charAt(j) == '#') {
            return 0;
        }
        if (i == grid.length - 1 && j == grid[0].length() - 1) {
            return 1;
        }
        return slowCount(grid, i + 1, j) + slowCount(grid, i, j + 1);
    }
}
