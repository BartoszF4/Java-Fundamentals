import java.util.List;

public class NumberVector {
    private final List<Double> elements;

    public NumberVector(List<Double> elements) {
        this.elements = List.copyOf(elements);
    }

    public int getLength() {
        return elements.size();
    }

    public double getElement(int index) {
        return elements.get(index);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < elements.size(); i++) {
            if (i > 0) {
                builder.append(", ");
            }
            double value = elements.get(i);
            if (value % 1 == 0) {
                builder.append((long) value);
            } else {
                builder.append(value);
            }
        }
        return builder.toString();
    }
}