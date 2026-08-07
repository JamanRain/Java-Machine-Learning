import data.Dataset;
import models.LinearRegression;

public class Main {
    public static void main(String[] args)
    {
        LinearRegression model = new LinearRegression();
       model.train(Dataset.X, Dataset.Y, 1000, 0.0000001);
        System.out.println();

        System.out.println("Prediction for 1700 sq ft:");

        System.out.println(model.predict(1700));
    }
}
