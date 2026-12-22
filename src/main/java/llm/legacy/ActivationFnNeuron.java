package llm.legacy;

public class ActivationFnNeuron {

    public static double calculate(
            double[] inputs,
            double[] weights,
            double bias) {

        double sum = 0;

        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * weights[i];
        }

        return sum + bias;
    }

    public static double relu(double x) {
        return Math.max(0, x);
    }

    public static void main(String[] args) {

        double[] inputs = {2, 3, -5};

        double[] weights = {
                0.5,
                0.2,
                0.8
        };

        double bias = 0;

        double z = calculate(inputs, weights, bias);

        double output = relu(z);

        System.out.println("Before activation: " + z);
        System.out.println("After ReLU: " + output);
    }
}

