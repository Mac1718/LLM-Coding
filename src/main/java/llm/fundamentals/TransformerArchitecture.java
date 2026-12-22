package llm.fundamentals;

/** Names the main Transformer ideas without pretending this is a trained model. */
public class TransformerArchitecture {
  public static void main(String[] args) {
    System.out.println("tokens -> embeddings -> attention -> feed-forward -> output probabilities");
    System.out.println("Attention lets each token consider other tokens in the context.");
  }
}
