package models;

public class LinearRegression {

    private double weight;
    private double bias;
    public LinearRegression()
    {
        weight = Math.random();
        bias = Math.random();
    }
    public double predict(double x)
    {
        return weight * x + bias;
    }
    public double calculateLoss(double[] X, double[] Y)
    {
        double loss = 0;
        for(int i = 0; i < X.length; i++)
        {
            double prediction = predict(X[i]);
            double error = Y[i] - prediction;
            loss += error * error;
        }
        return  loss/ X.length;
    }
    public void train(double[] X, double[] Y, int epochs, double learningRate)
    {
        for(int epoch = 1; epoch <= epochs; epoch++)
        {
           double gradientWeight = 0;
           double gradientBias = 0;
           for(int i = 0; i < X.length; i++)
           {
               double prediction = predict(X[i]);
               double error = prediction - Y[i];
               gradientWeight += error * X[i];
               gradientBias += error;
           }
           gradientWeight = (2.0/X.length) * gradientWeight;
           gradientBias = (2.0/X.length) * gradientBias;

           weight -= learningRate * gradientWeight;
           bias -= learningRate * gradientBias;

           if(epoch % 100 == 0)
           {
               double loss = calculateLoss(X,Y);
               System.out.printf("Epoch %4d | Loss = %.2f | Weight = %.6f | Bias = %.6f%n",
                       epoch,
                       loss,
                       weight,
                       bias);
           }
        }
    }



}
