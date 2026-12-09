import java.util.List;

public class DifferentVectorsLengthsException extends Exception {
    private final List<Integer> vectorLengths;

    public DifferentVectorsLengthsException(String msg, List<Integer> vectorLengths) {
        super(msg);
        this.vectorLengths = List.copyOf(vectorLengths);
    }

    public List<Integer> getVectorLengths() {
        return vectorLengths;
    }
}