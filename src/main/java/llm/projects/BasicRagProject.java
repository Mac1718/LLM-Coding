package llm.projects;

import java.util.*;

public class BasicRagProject {
  public static void main(String[] args) {
    String question = "Where does Java run?";
    List<String> docs =
        List.of("Java source compiles to bytecode.", "The JVM executes Java bytecode.");
    String context = docs.stream().filter(d -> d.contains("JVM")).findFirst().orElse("No evidence");
    System.out.println("Retrieved context: " + context);
    System.out.println("Answer: " + context + " (offline generation)");
  }
}
