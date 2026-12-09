import java.util.ArrayList;
import java.util.List;

public class VectorSum {
    public NumberVector sum(List<NumberVector> vectors) throws DifferentVectorsLengthsException {
        List<Integer> lengths = new ArrayList<>();
        for (NumberVector vector : vectors) {
            lengths.add(vector.getLength());
        }
        if (lengths.stream().distinct().count() > 1) {
            throw new DifferentVectorsLengthsException("Vectors have different lengths", lengths);
        }
        return add(vectors, lengths.get(0));
    }

    private NumberVector add(List<NumberVector> vectors, int length) {
        List<Double> result = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            double total = 0;
            for (NumberVector vector : vectors) {
                total += vector.getElement(i);
            }
            result.add(total);
        }
        return new NumberVector(result);
    }
}