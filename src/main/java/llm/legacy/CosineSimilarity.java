package llm.legacy;

public class CosineSimilarity {

    public static double cosineSimilarity(double[] a, double[] b) {

        double dotProduct = 0;
        double magnitudeA = 0;
        double magnitudeB = 0;

        for (int i = 0; i < a.length; i++) {

            dotProduct += a[i] * b[i];

            magnitudeA += a[i] * a[i];

            magnitudeB += b[i] * b[i];
        }

        magnitudeA = Math.sqrt(magnitudeA);
        magnitudeB = Math.sqrt(magnitudeB);

        return dotProduct / (magnitudeA * magnitudeB);
    }

    public static void main(String[] args) {

        double[] javaVector = {0.9, 0.8, 0.7};

        double[] pythonVector = {0.85, 0.75, 0.72};

        double similarity =
                cosineSimilarity(javaVector, pythonVector);

        System.out.println(similarity);
    }
}

