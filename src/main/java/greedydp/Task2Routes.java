package greedydp;

import java.util.Scanner;

// задание 2: количество маршрутов от левого верхнего узла к правому нижнему, ходить можно только вправо и вниз
// состояние: dp[i][j] это количество маршрутов от старта до клетки (i, j)
// начальное значение: dp[0][0] = 1, до старта ровно один способ дойти, ничего не делая
// переход: в клетку (i, j) приходим сверху или слева, поэтому dp[i][j] = dp[i-1][j] + dp[i][j-1]
// если клетка это препятствие #, в неё прийти нельзя, и dp[i][j] = 0
// ответ лежит в правой нижней клетке
// время O(rows * cols), потому что каждую клетку считаем один раз
// память O(rows * cols) на таблицу, при желании её можно сократить до O(cols), храня только текущую строку
public class Task2Routes {

    // grid это строки карты, символ . свободная клетка, # препятствие
    public static long countRoutes(String[] grid) {
        if (grid.length == 0 || grid[0].length() == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length();

        long[][] dp = new long[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i].charAt(j) == '#') {
                    dp[i][j] = 0;
                } else if (i == 0 && j == 0) {
                    dp[i][j] = 1;
                } else {
                    long fromTop = 0;
                    if (i > 0) {
                        fromTop = dp[i - 1][j];
                    }
                    long fromLeft = 0;
                    if (j > 0) {
                        fromLeft = dp[i][j - 1];
                    }
                    dp[i][j] = fromTop + fromLeft;
                }
            }
        }
        return dp[rows - 1][cols - 1];
    }

    // формат ввода: первая строка rows cols, потом rows строк карты
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int cols = scanner.nextInt();

        String[] grid = new String[rows];
        for (int i = 0; i < rows; i++) {
            grid[i] = scanner.next();
        }

        System.out.println(countRoutes(grid));
    }
}
