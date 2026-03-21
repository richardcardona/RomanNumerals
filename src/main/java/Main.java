import java.util.*;

public class Main {

    public static void main(String[] args) {
        Properties p = System.getProperties();
        @SuppressWarnings("unchecked")
        SortedSet<String> sortedPropKeys = new TreeSet(p.keySet());
        for (String key : sortedPropKeys) {
            System.out.printf("%s:<%s>%n", key, p.get(key));
        }
    }
}
