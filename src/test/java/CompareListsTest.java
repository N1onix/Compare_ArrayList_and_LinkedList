import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class CompareListsTest {

    @Test
    void testFillList() {
        List<Integer> list = new ArrayList<>();
        CompareLists.fillList(list, 5);

        assertEquals(5, list.size());
        assertEquals(0, list.get(0));
        assertEquals(4, list.get(4));
    }

    @Test
    void testMeasureAdd() {
        List<Integer> list = new ArrayList<>();

        long time = CompareLists.measure(list, 100, "add");

        // список должен содержать 100 элементов
        assertEquals(100, list.size());

        // время должно быть положительным
        assertTrue(time > 0);
    }

    @Test
    void testMeasureGet() {
        List<Integer> list = new ArrayList<>();
        CompareLists.fillList(list, 50);

        long time = CompareLists.measure(list, 50, "get");

        // список должен остаться того же размера
        assertEquals(50, list.size());
        assertTrue(time > 0);
    }

    @Test
    void testMeasureRemove() {
        List<Integer> list = new ArrayList<>();
        CompareLists.fillList(list, 30);

        long time = CompareLists.measure(list, 30, "remove");

        // все элементы должны быть удалены
        assertEquals(0, list.size());
        assertTrue(time > 0);
    }

    @Test
    void testMeasureUnknownOperation() {
        List<Integer> list = new ArrayList<>();

        Exception ex = assertThrows(
                IllegalArgumentException.class,
                () -> CompareLists.measure(list, 10, "unknown")
        );

        assertTrue(ex.getMessage().contains("Неизвестная операция"));
    }
}

