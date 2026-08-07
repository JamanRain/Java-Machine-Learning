package Preprocessing;

public class StandardScaler {

    private double mean;
    private double standardDeviation;

    public double[] fitTransform(double[] data)
    {
        mean = calculateMean(data);
        standardDeviation = calculateStandardDeviation(data);

        double[] scaled = new double[data.length];
        for(int i = 0; i < data.length; i++)
        {
            scaled[i] = (data[i] - mean)/standardDeviation;
        }
        return scaled;
    }
    public double transform(double value)
    {
        return (value - mean)/standardDeviation;
    }
    public double inverseTransform(double value)
    {
        return value * standardDeviation + mean;
    }
    private double calculateMean(double[] data)
    {
        double sum = 0;
        for(double x : data)
        {
            sum += x;
        }
        return sum/data.length;
    }
    private double calculateStandardDeviation(double[] data)
    {
        double variance = 0;
        for(double x : data)
        {
            variance += Math.pow(x - mean, 2);
        }
        variance /= data.length;

        return Math.sqrt(variance);
    }

}
