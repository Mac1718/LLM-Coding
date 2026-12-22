package llm.search;

import java.util.*;

public class SemanticSearchDemo {
  record Item(String text, double score) {}

  public static void main(String[] args) {
    List<Item> items =
        List.of(
            new Item("Java runs on the JVM", .92),
            new Item("Bananas are yellow", .12),
            new Item("Java supports classes", .86));
    items.stream()
        .sorted(Comparator.comparingDouble(Item::score).reversed())
        .limit(2)
        .forEach(System.out::println);
  }
}
