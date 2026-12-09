import java.util.List;
import java.util.Scanner;

public class VectorsApp {
    private final GetData getData;
    private final VectorSum vectorSum;
    private final ResultPrinter resultPrinter;

    public VectorsApp(GetData getData, VectorSum vectorSum, ResultPrinter resultPrinter) {
        this.getData = getData;
        this.vectorSum = vectorSum;
        this.resultPrinter = resultPrinter;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java VectorsApp <number of vectors>");
            return;
        }
        int count;
        try {
            count = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("The number of vectors must be an integer");
            return;
        }
        if (count < 1) {
            System.out.println("The number of vectors must be positive");
            return;
        }
        VectorsApp app = new VectorsApp(
                new GetData(new Scanner(System.in), new LineParser()),
                new VectorSum(),
                new ResultPrinter());
        app.run(count);
    }

    public void run(int count) {
        while (true) {
            List<NumberVector> vectors = getData.readVectors(count);
            try {
                resultPrinter.printSum(vectorSum.sum(vectors));
                return;
            } catch (DifferentVectorsLengthsException e) {
                resultPrinter.printMessage(e.getMessage());
                List<Integer> lengths = e.getVectorLengths();
                for (int i = 0; i < lengths.size(); i++) {
                    resultPrinter.printMessage("The length of the " + OrdinalNames.of(i) + " vector is " + lengths.get(i) + ".");
                }
                resultPrinter.printMessage("Please enter the vectors again.");
            }
        }
    }
}