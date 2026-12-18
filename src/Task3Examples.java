import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Task3Examples {
    private static int max(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }
        int max = values[0];
        for (int value : values) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    private static boolean hasNoPositive(int[] values) {
        for (int value : values) {
            if (value > 0) {
                return false;
            }
        }
        return true;
    }

    public static void run() {
        List<String> words = Arrays.asList("qwerty", "asdfg", "zx");
        List<Integer> numbers = Arrays.asList(1, -3, 7);
        List<int[]> arrays = Arrays.asList(new int[]{1, -2, 4}, new int[]{-4, 0, -1}, new int[]{0, -5});

        System.out.println("1. Функция");
        System.out.println("Длины строк: " + ListOperations.map(words, String::length));
        System.out.println("Модули чисел: " + ListOperations.map(numbers, Math::abs));
        System.out.println("Максимумы массивов: " + ListOperations.map(arrays, Task3Examples::max));

        System.out.println("2. Фильтр");
        System.out.println("Строки длиной от 3: " + ListOperations.filter(words, word -> word.length() >= 3));
        System.out.println("Без положительных чисел: " + ListOperations.filter(numbers, value -> value <= 0));
        List<int[]> filteredArrays = ListOperations.filter(arrays, Task3Examples::hasNoPositive);
        System.out.println("Массивы без положительных чисел: " +
                ListOperations.map(filteredArrays, array -> Arrays.toString(array)));

        System.out.println("3. Сокращение");
        System.out.println("Строка: " + ListOperations.reduce(words, "", String::concat));
        System.out.println("Сумма: " + ListOperations.reduce(numbers, 0, Integer::sum));
        List<List<Integer>> lists = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3), Arrays.asList(4, 5, 6));
        List<Integer> sizes = ListOperations.map(lists, List::size);
        System.out.println("Общее количество элементов: " + ListOperations.reduce(sizes, 0, Integer::sum));
        System.out.println("Сумма пустого списка: " + ListOperations.reduce(Collections.emptyList(), 0, Integer::sum));

        System.out.println("4. Коллекционирование");
        Map<Integer, List<Integer>> bySign = ListOperations.collect(numbers,
                () -> new LinkedHashMap<Integer, List<Integer>>(),
                (groups, value) -> groups.computeIfAbsent(Integer.signum(value), key -> new ArrayList<>()).add(value));
        System.out.println("Числа по знаку: " + bySign);

        List<String> wordsForGroups = Arrays.asList("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLength = ListOperations.collect(wordsForGroups,
                () -> new LinkedHashMap<Integer, List<String>>(),
                (groups, word) -> groups.computeIfAbsent(word.length(), key -> new ArrayList<>()).add(word));
        System.out.println("Строки по длине: " + byLength);

        List<String> repeatedWords = Arrays.asList("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = ListOperations.collect(repeatedWords, LinkedHashSet::new, Set::add);
        System.out.println("Уникальные строки: " + unique);
    }
}
