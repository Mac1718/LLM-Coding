package llm.embeddings;

public class CosineSimilarityDemo {
  static double cosine(double[] a, double[] b) {
    double dot = 0, aa = 0, bb = 0;
    for (int i = 0; i < a.length; i++) {
      dot += a[i] * b[i];
      aa += a[i] * a[i];
      bb += b[i] * b[i];
    }
    return dot / (Math.sqrt(aa) * Math.sqrt(bb));
  }

  public static void main(String[] args) {
    System.out.printf(
        "Similarity: %.3f%n", cosine(new double[] {1, 0, 1}, new double[] {.8, .1, .9}));
  }
}
