package llm.parameters;

public class ModelParametersDemo {
  public static void main(String[] args) {
    double temperature = .2;
    int maxTokens = 100;
    System.out.println("temperature=" + temperature + " (more predictable)");
    System.out.println("max output tokens=" + maxTokens);
  }
}
