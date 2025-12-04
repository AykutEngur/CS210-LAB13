import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class lab13Test {

    private lab13 lab;
    private Integer[] expected1;
    private Integer[] expected2;
    private Integer[] expected3;

    private final String inputFilename = "lab13_input_data.txt";
    private final String expectedFilename = "lab13_expected_results.txt";

    @BeforeEach
    public void setUp() throws Exception {
        lab = new lab13();
        lab.readData(inputFilename);

        List<Integer> r1 = new ArrayList<>();
        List<Integer> r2 = new ArrayList<>();
        List<Integer> r3 = new ArrayList<>();

        List<String> lines = Files.readAllLines(Paths.get(expectedFilename));
        List<Integer> current = null;

        for (String raw : lines) {
            String s = raw.trim();
            if (s.isEmpty()) continue;
            if (s.equalsIgnoreCase("result1")) { current = r1; continue; }
            if (s.equalsIgnoreCase("result2")) { current = r2; continue; }
            if (s.equalsIgnoreCase("result3")) { current = r3; continue; }
            if (current == null)
                throw new IllegalStateException("Expected label (result1/result2/result3) before numbers: " + s);
            current.add(Integer.parseInt(s));
        }

        expected1 = r1.toArray(new Integer[0]);
        expected2 = r2.toArray(new Integer[0]);
        expected3 = r3.toArray(new Integer[0]);
    }

    @Test
    public void testGetTotalCount() {
        assertEquals(1000, lab.getTotalCount());
    }

    @Test
    public void testGetOddCount() {
        assertEquals(507, lab.getOddCount());
    }

    @Test
    public void testGetEvenCount() {
        assertEquals(493, lab.getEvenCount());
    }

    @Test
    public void testGetDistinctGreaterThanFiveCount() {
        assertEquals(94, lab.getDistinctGreaterThanFiveCount());
    }

    @Test
    public void testGetResult1() {
        assertArrayEquals(expected1, lab.getResult1());
    }

    @Test
    public void testGetResult2() {
        assertArrayEquals(expected2, lab.getResult2());
    }

    @Test
    public void testGetResult3() {
        assertArrayEquals(expected3, lab.getResult3());
    }
}
