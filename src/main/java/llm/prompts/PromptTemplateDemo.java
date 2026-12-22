package llm.prompts;

public class PromptTemplateDemo {
  public static void main(String[] args) {
    String template = "Explain %s for a %s beginner.";
    System.out.println(template.formatted("embeddings", "Java"));
  }
}
