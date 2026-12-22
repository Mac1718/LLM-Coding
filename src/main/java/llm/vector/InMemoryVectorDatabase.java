package llm.vector;

import java.util.*;

public class InMemoryVectorDatabase {
  record Record(String id, double[] vector, String text) {}

  public static void main(String[] args) {
    List<Record> db = new ArrayList<>();
    db.add(new Record("1", new double[] {1, 0}, "Java basics"));
    db.add(new Record("2", new double[] {0, 1}, "Cooking basics"));
    System.out.println("Stored vectors: " + db.size());
    System.out.println(
        "A vector database stores vectors plus metadata for nearest-neighbor search.");
  }
}
