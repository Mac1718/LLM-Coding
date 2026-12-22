package llm.rag;

import java.util.*;

public class BasicRagOfflineDemo {
  public static void main(String[] args) {
    String question = "What runs Java?";
    List<String> chunks =
        List.of("Java code runs on the JVM.", "RAG retrieves context before generation.");
    String answer =
        chunks.stream()
            .filter(c -> c.toLowerCase().contains("jvm"))
            .findFirst()
            .orElse("I do not know.");
    System.out.println("Question: " + question + "\nRetrieved: " + answer + "\nAnswer: " + answer);
  }
}
