import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PerceptronUI extends JFrame {
    private JTextField txtLearningRate, txtEpochs, txtTrainFile, txtTestFile;
    private JTextField txtTestVector; // field for specific vector input
    private JButton btnTrain, btnTest, btnTestVector; // new button for testing specific vector
    private JTextArea txtOutput;
    private Perceptron perceptron;
    private List<Vector> trainingData;
    private List<Vector> testData;

    public PerceptronUI() {
        super("Perceptron Demo");
        setSize(780, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Learning Rate:"));
        txtLearningRate = new JTextField("0.001", 5);
        topPanel.add(txtLearningRate);

        topPanel.add(new JLabel("Epochs:"));
        txtEpochs = new JTextField("100", 5);
        topPanel.add(txtEpochs);

        topPanel.add(new JLabel("Training File:"));
        txtTrainFile = new JTextField("data/perceptron.data", 15);
        topPanel.add(txtTrainFile);

        topPanel.add(new JLabel("Test File:"));
        txtTestFile = new JTextField("data/perceptron.test.data", 15);
        topPanel.add(txtTestFile);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnTrain = new JButton("Train");
        btnTest = new JButton("Test");
        buttonPanel.add(btnTrain);
        buttonPanel.add(btnTest);
        middlePanel.add(buttonPanel);

        JPanel testVectorPanel = new JPanel(new FlowLayout());
        testVectorPanel.add(new JLabel("Test Vector (comma-separated):"));
        txtTestVector = new JTextField("5.1,3.5,1.4,0.2", 25);
        testVectorPanel.add(txtTestVector);
        btnTestVector = new JButton("Test Vector");
        testVectorPanel.add(btnTestVector);
        middlePanel.add(testVectorPanel);

        txtOutput = new JTextArea(10, 50);
        txtOutput.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtOutput);


        add(topPanel, BorderLayout.NORTH);
        add(middlePanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // Button actions
        btnTrain.addActionListener(e -> trainPerceptron());
        btnTest.addActionListener(e -> testPerceptron());
        btnTestVector.addActionListener(e -> testSpecificVector());

        setVisible(true);
    }

    private void trainPerceptron() {
        try {
            double lr = Double.parseDouble(txtLearningRate.getText());
            int epochs = Integer.parseInt(txtEpochs.getText());
            String trainFilePath = txtTrainFile.getText();

            LoadCsv loader = new LoadCsv();
            trainingData = loader.loadDpFromFile(trainFilePath);

            perceptron = new Perceptron(lr, epochs);
            perceptron.train(trainingData);

            txtOutput.append("Training completed successfully.\n");
        } catch (Exception ex) {
            ex.printStackTrace();
            txtOutput.append("Error during training: " + ex.getMessage() + "\n");
        }
    }

    private void testPerceptron() {
        if (perceptron == null) {
            txtOutput.append("Please train the model before testing.\n");
            return;
        }

        try {
            String testFilePath = txtTestFile.getText();
            LoadCsv loader = new LoadCsv();
            testData = loader.loadDpFromFile(testFilePath);

            double accuracy = perceptron.test(testData);
            txtOutput.append("Test Accuracy: " + accuracy + "%\n");
        } catch (Exception ex) {
            ex.printStackTrace();
            txtOutput.append("Error during testing: " + ex.getMessage() + "\n");
        }
    }

    private void testSpecificVector() {
        if (perceptron == null) {
            txtOutput.append("Please train the model before testing a vector.\n");
            return;
        }
        try {
            String vectorText = txtTestVector.getText();
            String[] parts = vectorText.split(",");
            double[] vectorValues = new double[parts.length+1];
            for (int i = 0; i < parts.length; i++) {
                vectorValues[i] = Double.parseDouble(parts[i].trim());
            }

            int predictedLabel = perceptron.predict(vectorValues);

            String predictedClass = (predictedLabel == 1) ? "Iris-virginica" : "Iris-versicolor";

            txtOutput.append("Predicted label for the input vector: " + predictedClass + "\n");
        } catch (Exception ex) {
            ex.printStackTrace();
            txtOutput.append("Error testing vector: " + ex.getMessage() + "\n");
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(PerceptronUI::new);
    }
}
