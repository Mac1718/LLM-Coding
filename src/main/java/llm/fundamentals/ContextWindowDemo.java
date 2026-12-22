package llm.fundamentals;

public class ContextWindowDemo {
  public static void main(String[] args) {
    int limit = 8;
    String text = "A context window is the maximum number of tokens considered at once.";
    String[] words = text.split(" ");
    System.out.println(
        "Words: " + words.length + ", demo limit: " + limit + ", fits: " + (words.length <= limit));
  }
}
