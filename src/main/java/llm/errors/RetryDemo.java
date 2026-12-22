package llm.errors;

public class RetryDemo {
  public static void main(String[] args) {
    int max = 3;
    for (int attempt = 1; attempt <= max; attempt++) {
      try {
        if (attempt < 3) throw new RuntimeException("temporary failure");
        System.out.println("Success on attempt " + attempt);
        break;
      } catch (RuntimeException e) {
        System.out.println("Attempt " + attempt + " failed; retrying safely.");
      }
    }
  }
}
