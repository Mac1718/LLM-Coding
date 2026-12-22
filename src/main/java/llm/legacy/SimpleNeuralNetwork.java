package llm.legacy;

public class SimpleNeuralNetwork {

    public static double relu(double x) {
        return Math.max(0, x);
    }

    public static double neuron(
            double[] inputs,
            double[] weights,
            double bias) {

        double sum = bias;

        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * weights[i];
        }

        return relu(sum);
    }

    public static void main(String[] args) {

        double[] inputs = {
                2,
                3,
                5
        };

        // Neuron 1
        double[] weights1 = {
                0.5,
                0.2,
                0.8
        };

        // Neuron 2
        double[] weights2 = {
                0.1,
                0.7,
                0.3
        };

        // Neuron 3
        double[] weights3 = {
                0.9,
                0.4,
                0.2
        };

        double output1 =
                neuron(inputs, weights1, 0);

        double output2 =
                neuron(inputs, weights2, 0);

        double output3 =
                neuron(inputs, weights3, 0);

        System.out.println("Neuron 1 = " + output1);
        System.out.println("Neuron 2 = " + output2);
        System.out.println("Neuron 3 = " + output3);
    }
}
