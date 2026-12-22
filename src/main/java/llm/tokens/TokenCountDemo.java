package llm.tokens;

public class TokenCountDemo {
  public static void main(String[] args) {
    String prompt = "Explain embeddings simply";
    int count = prompt.split("\\s+").length;
    System.out.println("Approximate tokens: " + count);
  }
}
