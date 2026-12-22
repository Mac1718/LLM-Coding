package llm.legacy;

public class Neuron {

    public static double calculate(
            double[] inputs,
            double[] weights,
            double bias) {

        double sum = 0;

        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * weights[i];
        }

        sum += bias;

        return sum;
    }

    public static void main(String[] args) {

        double[] inputs = {2, 3, 5};

        double[] weights = {
                0.5,
                0.2,
                0.8
        };

        double bias = 0;

        double output =
                calculate(inputs, weights, bias);

        System.out.println("Output = " + output);
    }
}
