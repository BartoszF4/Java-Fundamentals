import java.util.ArrayList;
import java.util.List;

public class LineParser {
    public NumberVector parse(String line) {
        List<Double> elements = new ArrayList<>();
        for (String part : line.split(",")) {
            try {
                elements.add(Double.parseDouble(part.trim()));
            } catch (NumberFormatException e) {
            }
        }
        return new NumberVector(elements);
    }
}