import java.util.*;

public class maps {
    public static void main(String[] args) {
        long start = System.nanoTime();

        Map<String, Integer> map1 = new HashMap<>();
        map1.put("8", 1);
        map1.put("5", 4);
        map1.put("2", 6);
        map1.put("6", 5);
        map1.put("8", 9);
        map1.put("6", 5);
        map1.put("3", 1);
        map1.put("4", 9);
        map1.put("2", 5);
        map1.put("7", 4);







        long end = System.nanoTime();
        long time = end - start;

        System.out.println("Hashmap : " + time + " ns");
        System.out.println(map1);

        // ── TreeMap ──────────────────────────────────────────
        start = System.nanoTime();

        Map<String, Integer> map2 = new TreeMap<>();
        map1.put("8", 1);
        map1.put("5", 4);
        map1.put("2", 6);
        map1.put("6", 5);
        map1.put("8", 9);
        map1.put("6", 5);
        map1.put("3", 1);
        map1.put("4", 9);
        map1.put("2", 5);
        map1.put("7", 4);

        end = System.nanoTime();
        time = end - start;          // reuse existing variable (no re-declaration)

        System.out.println("Treemap : " + time + " ns");
        System.out.println(map2);
    }
}