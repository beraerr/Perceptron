# Perceptron

A single-layer perceptron implementation in Java with a Swing GUI. This is a binary classifier that learns to distinguish between Iris-versicolor and Iris-virginica from the classic Iris dataset.

## What is a Perceptron?

The perceptron is the simplest form of a neural network—just one artificial neuron. Frank Rosenblatt came up with it back in 1958. The idea is straightforward: take some inputs, multiply each by a weight, sum them up, and if the result crosses a threshold, output 1; otherwise output 0.

Mathematically, for input vector **x** and weights **w**:

```
output = 1   if (w · x - bias) > 0
         0   otherwise
```

The dot product `w · x` gives you a weighted sum of the inputs. The bias shifts the decision boundary—it's basically a learnable threshold.

### The Learning Rule

When the perceptron makes a mistake, we adjust the weights using the delta rule:

```
w_new = w_old + α × (actual - predicted) × input
```

Where α (alpha) is the learning rate. If the perceptron predicted 0 but should have said 1, the error is positive, so we increase weights for inputs that were active. If it predicted 1 but should have said 0, we decrease them. Repeat this over many examples and epochs, and the weights converge to something that separates the two classes.

The bias gets updated similarly: `bias_new = bias_old - α × (actual - predicted)`

### Limitations

A perceptron can only solve linearly separable problems—cases where you can draw a straight line (or hyperplane in higher dimensions) between the two classes. It famously can't learn XOR. But for problems like distinguishing two Iris species based on petal/sepal measurements, it works fine.

## Project Structure

```
├── src/
│   ├── Perceptron.java      # Core algorithm: training, prediction, weight updates
│   ├── Vector.java          # Simple data point container (features + label)
│   ├── LoadCsv.java         # Loads data from CSV files
│   └── PerceptronUI.java    # Swing GUI for training and testing
├── data/
│   ├── perceptron.data      # Training set (70 samples)
│   └── perceptron.test.data # Test set (30 samples)
```

## The Data

Uses a subset of the Iris dataset with 4 features:
- Sepal length (cm)
- Sepal width (cm)
- Petal length (cm)
- Petal width (cm)

Two classes: Iris-versicolor (label 0) and Iris-virginica (label 1).

## How to Run

Compile and run from the project root:

```bash
javac -d out/production/Perceptron src/*.java
java -cp out/production/Perceptron PerceptronUI
```

Or just open it in IntelliJ/Eclipse and run `PerceptronUI.java`.

## Using the GUI

1. Set your learning rate (default 0.001) and number of epochs (default 100)
2. Click **Train** to train on the training data
3. Click **Test** to evaluate accuracy on the test set
4. You can also enter a comma-separated vector (4 values) and click **Test Vector** to classify a single sample

With the default settings, you should get 100% accuracy on the test set—these two Iris species are linearly separable with these features.

## Notes

- Weights are initialized randomly between 0 and 1
- The implementation uses online learning (updates weights after each sample, not in batches)
- The activation function is a simple step function (Heaviside)

