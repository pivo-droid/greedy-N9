package greedydp;

// результат выбора объектов: общий расход, общая польза и номера выбранных объектов
public class Selection {

    public final long cost;
    public final long value;
    // индексы выбранных объектов по возрастанию, нумерация с нуля
    public final int[] indices;

    // taken[i] равно true, если объект с индексом i выбран
    public Selection(long cost, long value, boolean[] taken) {
        this.cost = cost;
        this.value = value;

        int count = 0;
        for (boolean t : taken) {
            if (t) {
                count++;
            }
        }
        indices = new int[count];
        int position = 0;
        for (int i = 0; i < taken.length; i++) {
            if (taken[i]) {
                indices[position] = i;
                position++;
            }
        }
    }

    // строка для вывода: расход, польза и индексы через пробел
    public String toLine() {
        String line = cost + " " + value;
        for (int index : indices) {
            line += " " + index;
        }
        return line;
    }
}
