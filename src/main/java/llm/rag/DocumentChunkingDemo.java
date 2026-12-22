package llm.rag;

import java.util.*;

public class DocumentChunkingDemo {
  public static void main(String[] args) {
    String doc = "Java is simple. LLMs process tokens. Retrieval finds useful context.";
    int size = 25;
    for (int start = 0; start < doc.length(); start += size)
      System.out.println(
          Arrays.toString(doc.substring(start, Math.min(start + size, doc.length())).split(" ")));
  }
}
