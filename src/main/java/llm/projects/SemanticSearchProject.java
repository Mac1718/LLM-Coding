package llm.projects;

import java.util.*;

public class SemanticSearchProject {
  static double score(String q, String d) {
    Set<String> a = new HashSet<>(List.of(q.toLowerCase().split(" ")));
    Set<String> b = new HashSet<>(List.of(d.toLowerCase().split(" ")));
    a.retainAll(b);
    return a.size();
  }

  public static void main(String[] args) {
    String q = "java classes";
    List<String> docs =
        List.of("Java classes group code", "Banana recipes", "Java interfaces and classes");
    docs.stream()
        .sorted(Comparator.comparingDouble((String d) -> score(q, d)).reversed())
        .forEach(d -> System.out.println(score(q, d) + " -> " + d));
  }
}
