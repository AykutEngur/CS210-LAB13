import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class lab13 {

    private final List<Integer> data = new ArrayList<>();

    // Reads integers from the given file into 'data'
    public void readData(String filename) {
        data.clear();
        try (Stream<String> lines = Files.lines(Paths.get(filename))) {
            lines.map(String::trim)
                 .filter(s -> !s.isEmpty())
                 .map(Integer::parseInt)
                 .forEach(data::add);
        } catch (IOException e) {
            throw new RuntimeException(e);

    }}

    // --- Basic counts ---

    public long getTotalCount() {
        return data.stream().count();
    }

    public long getOddCount() {
        return data.stream().filter(n -> (n & 1) == 1).count();
    }

    public long getEvenCount() {
        return data.stream().filter(n -> (n & 1) == 0).count();
    }

    public long getDistinctGreaterThanFiveCount() {
        return data.stream().filter(n -> n > 5).distinct().count();
    }

    // --- Result methods ---

    // even values > 5 and < 50, sorted (duplicates kept)
    public Integer[] getResult1() {
        return data.stream()
                   .filter(n -> (n & 1) == 0 && n > 5 && n < 50)
                   .sorted()
                   .toArray(Integer[]::new);
    }

    // first 50 AFTER mapping: square then multiply by 3, order preserved
    public Integer[] getResult2() {
        return data.stream()
                   .map(n -> n * n * 3)
                   .limit(50)
                   .toArray(Integer[]::new);
    }

    // keep odds, multiply by 2, sort, skip first 20, then distinct
    public Integer[] getResult3() {
        return data.stream()
                   .filter(n -> (n & 1) == 1)
                   .map(n -> n * 2)
                   .sorted()
                   .skip(20)
                   .distinct()
                   .toArray(Integer[]::new);
    }

    // --- Main for manual testing ---
    public static void main(String[] args) {
        lab13 l = new lab13();
        l.readData("lab13_input_data.txt");
        System.out.println("Total: " + l.getTotalCount());
        System.out.println("Odd: " + l.getOddCount());
        System.out.println("Even: " + l.getEvenCount());
        System.out.println("Distinct >5: " + l.getDistinctGreaterThanFiveCount());
    }
}
