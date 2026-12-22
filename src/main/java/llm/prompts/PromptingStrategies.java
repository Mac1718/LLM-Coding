package llm.prompts;

public class PromptingStrategies {
  public static void main(String[] args) {
    System.out.println("Zero-shot: Translate 'hello'.");
    System.out.println("Few-shot: cat->gato; dog->perro; bird->?");
    System.out.println(
        "Safe reasoning instruction: solve step by step, then give only the answer.");
  }
}
