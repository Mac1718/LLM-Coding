package llm.embeddings;

import java.util.*;

/** A hand-written vector illustrates the shape of an embedding. */
public class EmbeddingDemo {
  public static void main(String[] args) {
    Map<String, double[]> e =
        Map.of("java", new double[] {.9, .8, .1}, "coffee", new double[] {.2, .3, .9});
    System.out.println("java embedding=" + Arrays.toString(e.get("java")));
  }
}
