package llm.legacy;

public class GradientDescent {

    public static void main(String[] args) {

        double x = 2;
        double actual = 10;

        double weight = 1;

        double learningRate = 0.01;

        for (int epoch = 1; epoch <= 1000; epoch++) {

            // Forward pass
            double prediction = weight * x;

            // Error
            double error = prediction - actual;

            // Gradient for squared error
            double gradient = 2 * error * x;

            // Update weight
            weight = weight - learningRate * gradient;

            if (epoch % 5 == 0) {
                System.out.println(
                        "Epoch: " + epoch +
                        " Weight: " + weight +
                        " Prediction: " + prediction
                );
            }
        }

        System.out.println(
                "Final weight = " + weight
        );
    }
}
