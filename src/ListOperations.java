import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ListOperations {
    public static <T, P> List<P> map(List<T> source, Function<? super T, ? extends P> function) {
        List<P> result = new ArrayList<>();
        for (T value : source) {
            result.add(function.apply(value));
        }
        return result;
    }

    public static <T> List<T> filter(List<T> source, Predicate<? super T> predicate) {
        List<T> result = new ArrayList<>();
        for (T value : source) {
            if (predicate.test(value)) {
                result.add(value);
            }
        }
        return result;
    }

    // The identity is the result for an empty list and must be non-null.
    public static <T> T reduce(List<T> source, T identity, BinaryOperator<T> operation) {
        T result = Objects.requireNonNull(identity, "Identity cannot be null");
        for (T value : source) {
            result = operation.apply(result, value);
        }
        return result;
    }

    public static <T, P> P collect(List<T> source, Supplier<P> factory, BiConsumer<P, ? super T> accumulator) {
        P result = factory.get();
        for (T value : source) {
            accumulator.accept(result, value);
        }
        return result;
    }
}
