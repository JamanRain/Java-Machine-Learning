package Math;
import java.util.*;

public class Vector {
    private final double[] values;
    public Vector(double[] values)
    {
        this.values = Arrays.copyOf(values, values.length);
    }
    public int size()
    {
        return values.length;
    }
    public double get(int index)
    {
        return values[index];
    }
    public void set(int index, double value)
    {
        values[index] = value;
    }
    public double[] toArray()
    {
        return Arrays.copyOf(values, values.length);
    }
    public Vector add(Vector other)
    {
        if(size() != other.size())
        {
            throw new IllegalArgumentException("Vector sizes do not match");
        }
        double[] result = new double[size()];
        for(int i = 0; i < size(); i++)
        {
            result[i] = values[i] + other.values[i];
        }
        return new Vector(result);
    }
    public Vector subtract(Vector other)
    {
        if(size() != other.size())
        {
            throw new IllegalArgumentException("Vector sizes do not match");
        }
        double[] result = new double[size()];
        for(int i = 0; i < size(); i++)
        {
            result[i] = values[i] - other.values[i];
        }
        return new Vector(result);
    }
    public Vector multiply(double scalar) {

        double[] result = new double[size()];

        for (int i = 0; i < size(); i++) {

            result[i] = values[i] * scalar;

        }

        return new Vector(result);

    }
    public double dot(Vector other) {

        if (size() != other.size()) {
            throw new IllegalArgumentException("Vector sizes do not match.");
        }

        double sum = 0.0;

        for (int i = 0; i < size(); i++) {

            sum += values[i] * other.values[i];

        }

        return sum;
    }
}
