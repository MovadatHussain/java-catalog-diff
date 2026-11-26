import java.nio.file.*;
import java.math.*;
import java.time.*;
import java.util.*;

class Main {
    static String[] fields(String row, int count) {
        String[] values = row.split(",", -1);
        if (values.length != count) throw new IllegalArgumentException("unexpected column count: " + row);
        for (int i = 0; i < values.length; i++) {
            values[i] = values[i].strip();
            if (values[i].isEmpty()) throw new IllegalArgumentException("empty field: " + row);
        }
        return values;
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("usage: java Main.java input.txt");
        var rows = Files.readAllLines(Path.of(args[0]));
        var before = new TreeMap<String,String>();
        var after = new TreeMap<String,String>();
        for (String row : rows) {
            var f = fields(row, 3);
            var snapshot = switch(f[0]) {
                case "before" -> before;
                case "after" -> after;
                default -> throw new IllegalArgumentException("unknown snapshot");
            };
            if (snapshot.putIfAbsent(f[1], f[2]) != null) throw new IllegalArgumentException("duplicate SKU");
        }
        var ids = new TreeSet<>(before.keySet());
        ids.addAll(after.keySet());
        for (String id : ids) {
            if (!before.containsKey(id)) System.out.println("added " + id);
            else if (!after.containsKey(id)) System.out.println("removed " + id);
            else if (!before.get(id).equals(after.get(id))) System.out.println("renamed " + id);
        }
    }
}
