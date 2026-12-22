package llm.api;

public class ApiCredentialCheck {
  public static void main(String[] args) {
    String key = System.getenv("OPENAI_API_KEY");
    if (key == null || key.isBlank()) {
      System.out.println("No OPENAI_API_KEY found; offline demo continues safely.");
    } else System.out.println("API key found (value not printed).");
  }
}
