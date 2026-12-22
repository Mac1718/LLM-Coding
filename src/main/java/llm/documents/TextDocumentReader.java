package llm.documents;

import java.nio.file.*;

public class TextDocumentReader {
  public static void main(String[] args) throws Exception {
    Path p = Path.of(args.length > 0 ? args[0] : "README.md");
    if (Files.exists(p))
      System.out.println(
          Files.readString(p)
              .lines()
              .limit(3)
              .reduce("", (a, b) -> a + b + System.lineSeparator()));
    else System.out.println("Document not found: " + p);
  }
}
