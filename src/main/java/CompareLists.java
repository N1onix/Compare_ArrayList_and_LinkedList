import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CompareLists {

    /**
     * Заполняет список числами от 0 до count - 1.
     * Используется перед тестированием методов get/remove,
     * чтобы список был гарантированно корректного размера.
     *
     * @param list  список для заполнения
     * @param count количество элементов
     */
    public static void fillList(List<Integer> list, int count) {
        for (int i = 0; i < count; i++) {
            list.add(i);
        }
    }

    /**
     * Измеряет время выполнения операции над коллекцией.
     * Поддерживаемые методы: "add", "get", "remove".
     *
     * @param list  список, над которым выполняется метод
     * @param count сколько раз выполнять метод
     * @param m    тип метода
     * @return время выполнения в наносекундах
     */
    public static long measure(List<Integer> list, int count, String m) {
        long start = System.nanoTime();

        switch (m) {
            case "add" -> {
                for (int i = 0; i < count; i++) {
                    list.add(i);
                }
            }
            case "get" -> {
                for (int i = 0; i < count; i++) {
                    list.get(i % list.size());
                }
            }
            case "remove" -> {
                for (int i = 0; i < count; i++) {
                    list.remove(list.size() - 1); // удаляем с конца
                }
            }
            default -> throw new IllegalArgumentException("Неизвестная операция: " + m);
        }

        return System.nanoTime() - start;
    }

    /**
     * Выводит строку результатов замера в табличном формате.
     *
     * @param method название тестируемого метода ("add", "get", "remove")
     * @param count  количество повторений
     * @param timeNs время выполнения в наносекундах
     * @param type   тип списка ("ArrayList" или "LinkedList")
     */
    public static void printRow(String method, int count, long timeNs, String type) {
        System.out.printf("%-10s | %-10s | %-10d | %-15d%n",
                method, type, count, timeNs);
    }

    /**
     * Запускает серию тестов для сравнения производительности
     * методов add, get и remove у ArrayList и LinkedList.
     * Тест выполняется для двух наборов повторов: 1000 и 10000.
     * Для каждой операции создаются отдельные списки.
     * Итоги каждого замера выводятся в виде таблицы.
     *
     * @param args аргументы командной строки (не используются)
     */

    public static void main(String[] args) {

        int[] tests = {1000, 10000};

        System.out.println("Метод      | Тип списка | Повторы    | Время (нс)");
        System.out.println("-----------+------------+------------+----------------------");

        for (int count : tests) {

            // --- ADD ---
            List<Integer> arrAdd = new ArrayList<>();
            List<Integer> linkAdd = new LinkedList<>();

            long t1 = measure(arrAdd, count, "add");
            long t2 = measure(linkAdd, count, "add");

            printRow("add", count, t1, "ArrayList");
            printRow("add", count, t2, "LinkedList");

            // --- GET ---
            List<Integer> arrGet = new ArrayList<>();
            List<Integer> linkGet = new LinkedList<>();

            fillList(arrGet, count);
            fillList(linkGet, count);

            long t3 = measure(arrGet, count, "get");
            long t4 = measure(linkGet, count, "get");

            printRow("get", count, t3, "ArrayList");
            printRow("get", count, t4, "LinkedList");

            // --- REMOVE ---
            List<Integer> arrRemove = new ArrayList<>();
            List<Integer> linkRemove = new LinkedList<>();

            fillList(arrRemove, count);
            fillList(linkRemove, count);

            long t5 = measure(arrRemove, count, "remove");
            long t6 = measure(linkRemove, count, "remove");

            printRow("remove", count, t5, "ArrayList");
            printRow("remove", count, t6, "LinkedList");
        }
    }
}

